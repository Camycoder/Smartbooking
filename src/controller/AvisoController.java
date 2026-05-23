package controller;

import model.Aviso;
import java.sql.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class AvisoController {

    public List<Aviso> listarAtivos() {
        List<Aviso> lista = new ArrayList<Aviso>();
        String sql = "SELECT * FROM avisos WHERE ativo = 1 ORDER BY data_publicacao DESC";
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

    public boolean publicar(String titulo, String conteudo) {
        String sql = "INSERT INTO avisos (titulo, conteudo) VALUES (?, ?)";
        try {
            Connection con = Banco.getConexao();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, titulo);
            ps.setString(2, conteudo);
            ps.executeUpdate();
            ps.close();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean desativar(int id) {
        String sql = "UPDATE avisos SET ativo = 0 WHERE id = ?";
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

    private Aviso construir(ResultSet rs) throws SQLException {
        Timestamp ts = rs.getTimestamp("data_publicacao");
        Date data = ts != null ? new Date(ts.getTime()) : new Date();
        return new Aviso(
            rs.getInt("id"),
            rs.getString("titulo"),
            rs.getString("conteudo"),
            data,
            rs.getBoolean("ativo")
        );
    }
}
