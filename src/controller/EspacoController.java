package controller;

import model.Espaco;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EspacoController {

    public List<Espaco> listarAtivos() {
        return listar("SELECT * FROM espacos WHERE ativo = 1 ORDER BY nome");
    }

    public List<Espaco> listarTodos() {
        return listar("SELECT * FROM espacos ORDER BY nome");
    }

    private List<Espaco> listar(String sql) {
        List<Espaco> lista = new ArrayList<Espaco>();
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

    private Espaco construir(ResultSet rs) throws SQLException {
        return new Espaco(
            rs.getInt("id"),
            rs.getString("nome"),
            rs.getString("descricao"),
            rs.getInt("capacidade"),
            rs.getString("regras"),
            rs.getBoolean("ativo")
        );
    }

    public Espaco buscarPorId(int id) {
        try {
            Connection con = Banco.getConexao();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM espacos WHERE id = ?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Espaco e = construir(rs);
                rs.close(); ps.close();
                return e;
            }
            rs.close(); ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean cadastrar(String nome, String descricao, int capacidade, String regras) {
        String sql = "INSERT INTO espacos (nome, descricao, capacidade, regras) VALUES (?, ?, ?, ?)";
        try {
            Connection con = Banco.getConexao();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nome);
            ps.setString(2, descricao);
            ps.setInt(3, capacidade);
            ps.setString(4, regras);
            ps.executeUpdate();
            ps.close();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean atualizar(int id, String nome, String descricao, int capacidade, String regras) {
        String sql = "UPDATE espacos SET nome=?, descricao=?, capacidade=?, regras=? WHERE id=?";
        try {
            Connection con = Banco.getConexao();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nome);
            ps.setString(2, descricao);
            ps.setInt(3, capacidade);
            ps.setString(4, regras);
            ps.setInt(5, id);
            ps.executeUpdate();
            ps.close();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean alterarAtivo(int id, boolean ativo) {
        try {
            Connection con = Banco.getConexao();
            PreparedStatement ps = con.prepareStatement("UPDATE espacos SET ativo=? WHERE id=?");
            ps.setBoolean(1, ativo);
            ps.setInt(2, id);
            ps.executeUpdate();
            ps.close();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
