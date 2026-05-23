package controller;

import model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ReservaController {

    private EspacoController espacoCtrl   = new EspacoController();
    private UsuarioController usuarioCtrl = new UsuarioController();

    public boolean verificarDisponibilidade(int espacoId, Date data, TurnoReserva turno) {
        String sql = "SELECT id FROM reservas WHERE espaco_id=? AND data_reserva=? AND turno=? AND status='CONFIRMADA'";
        try {
            Connection con = Banco.getConexao();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, espacoId);
            ps.setDate(2, new java.sql.Date(data.getTime()));
            ps.setString(3, turno.name());
            ResultSet rs = ps.executeQuery();
            boolean ocupado = rs.next();
            rs.close(); ps.close();
            return !ocupado;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean criarReserva(int moradorId, int espacoId, Date data, TurnoReserva turno) {
        if (!verificarDisponibilidade(espacoId, data, turno)) return false;
        String sql = "INSERT INTO reservas (morador_id, espaco_id, data_reserva, turno, status) VALUES (?,?,?,?,'CONFIRMADA')";
        try {
            Connection con = Banco.getConexao();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, moradorId);
            ps.setInt(2, espacoId);
            ps.setDate(3, new java.sql.Date(data.getTime()));
            ps.setString(4, turno.name());
            ps.executeUpdate();
            ps.close();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean cancelarReserva(int reservaId) {
        try {
            Connection con = Banco.getConexao();
            PreparedStatement ps = con.prepareStatement(
                "UPDATE reservas SET status='CANCELADA' WHERE id=? AND status='CONFIRMADA'");
            ps.setInt(1, reservaId);
            int linhas = ps.executeUpdate();
            ps.close();
            return linhas > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean registrarCheckIn(int reservaId) {
        try {
            Connection con = Banco.getConexao();
            PreparedStatement ps = con.prepareStatement(
                "UPDATE reservas SET check_in=NOW() WHERE id=?");
            ps.setInt(1, reservaId);
            ps.executeUpdate();
            ps.close();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean registrarCheckOut(int reservaId) {
        try {
            Connection con = Banco.getConexao();
            PreparedStatement ps = con.prepareStatement(
                "UPDATE reservas SET check_out=NOW(), status='CONCLUIDA' WHERE id=?");
            ps.setInt(1, reservaId);
            ps.executeUpdate();
            ps.close();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean marcarNoShow(int reservaId) {
        try {
            Connection con = Banco.getConexao();
            PreparedStatement ps = con.prepareStatement(
                "UPDATE reservas SET status='NO_SHOW' WHERE id=? AND status='CONFIRMADA'");
            ps.setInt(1, reservaId);
            int linhas = ps.executeUpdate();
            ps.close();
            return linhas > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Reserva> listarTodas() {
        return executarConsulta("SELECT * FROM reservas ORDER BY data_reserva DESC");
    }

    public List<Reserva> listarDeHoje() {
        return executarConsulta(
            "SELECT * FROM reservas WHERE data_reserva = CURDATE() AND status='CONFIRMADA' ORDER BY turno");
    }

    public List<Reserva> listarPorMorador(int moradorId) {
        List<Reserva> lista = new ArrayList<Reserva>();
        String sql = "SELECT * FROM reservas WHERE morador_id=? ORDER BY data_reserva DESC";
        try {
            Connection con = Banco.getConexao();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, moradorId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(construir(rs));
            }
            rs.close(); ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public Reserva buscarPorId(int id) {
        try {
            Connection con = Banco.getConexao();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM reservas WHERE id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Reserva r = construir(rs);
                rs.close(); ps.close();
                return r;
            }
            rs.close(); ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    private List<Reserva> executarConsulta(String sql) {
        List<Reserva> lista = new ArrayList<Reserva>();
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

    private Reserva construir(ResultSet rs) throws SQLException {
        int moradorId = rs.getInt("morador_id");
        int espacoId  = rs.getInt("espaco_id");

        Morador morador = buscarMorador(moradorId);
        Espaco  espaco  = espacoCtrl.buscarPorId(espacoId);

        java.sql.Date sqlData = rs.getDate("data_reserva");
        Date data = sqlData != null ? new Date(sqlData.getTime()) : new Date();

        TurnoReserva turno   = TurnoReserva.fromString(rs.getString("turno"));
        StatusReserva status = StatusReserva.valueOf(rs.getString("status"));

        Reserva reserva = new Reserva(rs.getInt("id"), morador, espaco, data, turno, status);

        Timestamp ci = rs.getTimestamp("check_in");
        Timestamp co = rs.getTimestamp("check_out");
        if (ci != null) reserva.setDataCheckIn(new Date(ci.getTime()));
        if (co != null) reserva.setDataCheckOut(new Date(co.getTime()));

        return reserva;
    }

    private Morador buscarMorador(int id) {
        List<Morador> moradores = usuarioCtrl.listarMoradores();
        for (int i = 0; i < moradores.size(); i++) {
            if (moradores.get(i).getId() == id) return moradores.get(i);
        }
        return new Morador(id, "Desconhecido", "", "", "");
    }

    public int contarReservasHoje() {
        try {
            Connection con = Banco.getConexao();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(
                "SELECT COUNT(*) FROM reservas WHERE data_reserva=CURDATE() AND status='CONFIRMADA'");
            if (rs.next()) { int n = rs.getInt(1); rs.close(); st.close(); return n; }
            rs.close(); st.close();
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }
}
