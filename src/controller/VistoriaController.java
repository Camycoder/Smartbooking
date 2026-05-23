package controller;

import model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class VistoriaController {

    private ReservaController reservaCtrl = new ReservaController();
    private UsuarioController usuarioCtrl = new UsuarioController();

    public int criarVistoria(int reservaId, int conciergeId, String tipo) {
        String sql = "INSERT INTO vistorias (reserva_id, concierge_id, tipo, finalizada) VALUES (?,?,?,0)";
        try {
            Connection con = Banco.getConexao();
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, reservaId);
            ps.setInt(2, conciergeId);
            ps.setString(3, tipo);
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            int id = -1;
            if (rs.next()) id = rs.getInt(1);
            rs.close(); ps.close();

            if (id > 0) {
                inserirItenspadrao(id);
            }
            return id;
        } catch (SQLException e) {
            e.printStackTrace();
            return -1;
        }
    }

    private void inserirItenspadrao(int vistoriaId) throws SQLException {
        String[] itens = {"Limpeza geral", "Mobiliario", "Equipamentos", "Iluminacao", "Ar condicionado"};
        String sql = "INSERT INTO itens_vistoria (vistoria_id, descricao, ok) VALUES (?,?,1)";
        Connection con = Banco.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);
        for (String item : itens) {
            ps.setInt(1, vistoriaId);
            ps.setString(2, item);
            ps.addBatch();
        }
        ps.executeBatch();
        ps.close();
    }

    public boolean finalizarVistoria(int vistoriaId) {
        try {
            Connection con = Banco.getConexao();
            PreparedStatement ps = con.prepareStatement(
                "UPDATE vistorias SET finalizada=1 WHERE id=?");
            ps.setInt(1, vistoriaId);
            ps.executeUpdate();
            ps.close();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean atualizarItem(int itemId, boolean ok, String observacao) {
        String sql = "UPDATE itens_vistoria SET ok=?, observacao=? WHERE id=?";
        try {
            Connection con = Banco.getConexao();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setBoolean(1, ok);
            ps.setString(2, observacao);
            ps.setInt(3, itemId);
            ps.executeUpdate();
            ps.close();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Vistoria> listarPendentes() {
        return listar("SELECT * FROM vistorias WHERE finalizada=0 ORDER BY data_hora DESC");
    }

    public List<Vistoria> listarTodas() {
        return listar("SELECT * FROM vistorias ORDER BY data_hora DESC");
    }

    private List<Vistoria> listar(String sql) {
        List<Vistoria> lista = new ArrayList<Vistoria>();
        try {
            Connection con = Banco.getConexao();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                lista.add(construir(rs));
            }
            rs.close(); st.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public List<ItemVistoria> listarItens(int vistoriaId) {
        List<ItemVistoria> lista = new ArrayList<ItemVistoria>();
        try {
            Connection con = Banco.getConexao();
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM itens_vistoria WHERE vistoria_id=? ORDER BY id");
            ps.setInt(1, vistoriaId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new ItemVistoria(
                    rs.getInt("id"),
                    rs.getInt("vistoria_id"),
                    rs.getString("descricao"),
                    rs.getBoolean("ok"),
                    rs.getString("observacao")
                ));
            }
            rs.close(); ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    private Vistoria construir(ResultSet rs) throws SQLException {
        int reservaId   = rs.getInt("reserva_id");
        int conciergeId = rs.getInt("concierge_id");

        Reserva reserva     = reservaCtrl.buscarPorId(reservaId);
        Concierge concierge = buscarConcierge(conciergeId);

        Timestamp ts = rs.getTimestamp("data_hora");
        Date dataHora = ts != null ? new Date(ts.getTime()) : new Date();

        return new Vistoria(
            rs.getInt("id"),
            reserva,
            concierge,
            dataHora,
            rs.getString("tipo"),
            rs.getBoolean("finalizada")
        );
    }

    private Concierge buscarConcierge(int id) {
        List<Concierge> lista = usuarioCtrl.listarConcierges();
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == id) return lista.get(i);
        }
        return new Concierge(id, "Desconhecido", "", "", "");
    }

    public boolean aplicarPenalidade(int moradorId, int reservaId, String tipo, String motivo, double valor) {
        String sql = "INSERT INTO penalidades (morador_id, reserva_id, tipo, motivo, valor) VALUES (?,?,?,?,?)";
        try {
            Connection con = Banco.getConexao();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, moradorId);
            ps.setInt(2, reservaId);
            ps.setString(3, tipo);
            ps.setString(4, motivo);
            ps.setDouble(5, valor);
            ps.executeUpdate();
            ps.close();

            if ("ADVERTENCIA".equals(tipo)) {
                PreparedStatement ps2 = con.prepareStatement(
                    "UPDATE usuarios SET advertencias = advertencias + 1 WHERE id=?");
                ps2.setInt(1, moradorId);
                ps2.executeUpdate();
                ps2.close();
            }
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public int contarPendentes() {
        try {
            Connection con = Banco.getConexao();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM vistorias WHERE finalizada=0");
            if (rs.next()) { int n = rs.getInt(1); rs.close(); st.close(); return n; }
            rs.close(); st.close();
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }

    public List<Object[]> listarPenalidadesTodos() {
        List<Object[]> lista = new ArrayList<Object[]>();
        String sql = "SELECT p.id, u.nome, p.tipo, p.motivo, p.valor, p.data " +
                     "FROM penalidades p JOIN usuarios u ON p.morador_id=u.id ORDER BY p.data DESC";
        try {
            Connection con = Banco.getConexao();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Object[] row = {
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("tipo"),
                    rs.getString("motivo"),
                    rs.getDouble("valor"),
                    rs.getTimestamp("data")
                };
                lista.add(row);
            }
            rs.close(); st.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
