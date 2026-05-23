package controller;

import model.Entrega;
import java.sql.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class EntregaController {

    public List<Entrega> listarTodas() {
        List<Entrega> lista = new ArrayList<Entrega>();
        String sql = "SELECT * FROM entregas ORDER BY data_hora DESC";
        try {
            Connection con = Banco.getConexao();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                lista.add(construir(rs));
            }
            rs.close();
            st.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public List<Entrega> listarPendentes() {
        List<Entrega> lista = new ArrayList<Entrega>();
        String sql = "SELECT * FROM entregas WHERE retirado = 0 ORDER BY data_hora DESC";
        try {
            Connection con = Banco.getConexao();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                lista.add(construir(rs));
            }
            rs.close();
            st.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean registrar(String apartamento, String destinatario, String descricao) {
        String sql = "INSERT INTO entregas (apartamento, destinatario, descricao) VALUES (?, ?, ?)";
        try {
            Connection con = Banco.getConexao();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, apartamento);
            ps.setString(2, destinatario);
            ps.setString(3, descricao);
            ps.executeUpdate();
            ps.close();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean marcarRetirado(int id) {
        String sql = "UPDATE entregas SET retirado = 1 WHERE id = ?";
        try {
            Connection con = Banco.getConexao();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private Entrega construir(ResultSet rs) throws SQLException {
        Timestamp ts = rs.getTimestamp("data_hora");
        Date dataHora = ts != null ? new Date(ts.getTime()) : new Date();
        return new Entrega(
            rs.getInt("id"),
            rs.getString("apartamento"),
            rs.getString("destinatario"),
            rs.getString("descricao"),
            dataHora,
            rs.getBoolean("retirado")
        );
    }
}
