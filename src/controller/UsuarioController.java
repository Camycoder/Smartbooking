package controller;

import model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioController {

    public List<Morador> listarMoradores() {
        List<Morador> lista = new ArrayList<Morador>();
        try {
            Connection con = Banco.getConexao();
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM usuarios WHERE tipo='MORADOR' ORDER BY nome");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Morador m = new Morador(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("email"),
                    rs.getString("senha"),
                    rs.getString("apartamento") == null ? "" : rs.getString("apartamento")
                );
                m.setAtivo(rs.getBoolean("ativo"));
                m.setAdvertencias(rs.getInt("advertencias"));
                lista.add(m);
            }
            rs.close(); ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public List<Concierge> listarConcierges() {
        List<Concierge> lista = new ArrayList<Concierge>();
        try {
            Connection con = Banco.getConexao();
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM usuarios WHERE tipo='CONCIERGE' ORDER BY nome");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Concierge c = new Concierge(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("email"),
                    rs.getString("senha"),
                    rs.getString("turno") == null ? "" : rs.getString("turno")
                );
                c.setAtivo(rs.getBoolean("ativo"));
                lista.add(c);
            }
            rs.close(); ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public List<Usuario> listarTodos() {
        List<Usuario> lista = new ArrayList<Usuario>();
        try {
            Connection con = Banco.getConexao();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM usuarios ORDER BY tipo, nome");
            while (rs.next()) {
                String tipo = rs.getString("tipo");
                Usuario u;
                if ("ADMINISTRADOR".equals(tipo)) {
                    u = new Administrador(rs.getInt("id"), rs.getString("nome"),
                            rs.getString("email"), rs.getString("senha"));
                } else if ("CONCIERGE".equals(tipo)) {
                    u = new Concierge(rs.getInt("id"), rs.getString("nome"),
                            rs.getString("email"), rs.getString("senha"),
                            rs.getString("turno") == null ? "" : rs.getString("turno"));
                } else {
                    Morador m = new Morador(rs.getInt("id"), rs.getString("nome"),
                            rs.getString("email"), rs.getString("senha"),
                            rs.getString("apartamento") == null ? "" : rs.getString("apartamento"));
                    m.setAdvertencias(rs.getInt("advertencias"));
                    u = m;
                }
                u.setAtivo(rs.getBoolean("ativo"));
                lista.add(u);
            }
            rs.close(); st.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean emailJaCadastrado(String email) {
        try {
            Connection con = Banco.getConexao();
            PreparedStatement ps = con.prepareStatement(
                "SELECT id FROM usuarios WHERE email = ?");
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            boolean existe = rs.next();
            rs.close(); ps.close();
            return existe;
        } catch (SQLException e) {
            e.printStackTrace();
            return true;
        }
    }

    public boolean cadastrarMorador(String nome, String email, String senha, String apartamento) {
        String sql = "INSERT INTO usuarios (nome, email, senha, tipo, apartamento) VALUES (?,?,?,'MORADOR',?)";
        try {
            Connection con = Banco.getConexao();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nome);
            ps.setString(2, email);
            ps.setString(3, senha);
            ps.setString(4, apartamento);
            ps.executeUpdate();
            ps.close();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean cadastrarConcierge(String nome, String email, String senha, String turno) {
        String sql = "INSERT INTO usuarios (nome, email, senha, tipo, turno) VALUES (?,?,?,'CONCIERGE',?)";
        try {
            Connection con = Banco.getConexao();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nome);
            ps.setString(2, email);
            ps.setString(3, senha);
            ps.setString(4, turno);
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
            PreparedStatement ps = con.prepareStatement(
                "UPDATE usuarios SET ativo=? WHERE id=?");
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

    public boolean atualizarSenha(int id, String novaSenha) {
        try {
            Connection con = Banco.getConexao();
            PreparedStatement ps = con.prepareStatement(
                "UPDATE usuarios SET senha=? WHERE id=?");
            ps.setString(1, novaSenha);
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
