package controller;

import model.*;
import java.sql.*;

public class AuthController {

    private static Usuario usuarioLogado;

    public Usuario autenticar(String email, String senha) {
        String sql = "SELECT * FROM usuarios WHERE email = ? AND senha = ? AND ativo = 1";
        try {
            Connection con = Banco.getConexao();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, senha);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                usuarioLogado = construirUsuario(rs);
                rs.close();
                ps.close();
                return usuarioLogado;
            }
            rs.close();
            ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    private Usuario construirUsuario(ResultSet rs) throws SQLException {
        int    id    = rs.getInt("id");
        String nome  = rs.getString("nome");
        String email = rs.getString("email");
        String senha = rs.getString("senha");
        String tipo  = rs.getString("tipo");
        boolean ativo = rs.getBoolean("ativo");

        Usuario u;
        if ("ADMINISTRADOR".equals(tipo)) {
            u = new Administrador(id, nome, email, senha);
        } else if ("CONCIERGE".equals(tipo)) {
            String turno = rs.getString("turno");
            u = new Concierge(id, nome, email, senha, turno == null ? "" : turno);
        } else {
            String apartamento = rs.getString("apartamento");
            int advertencias   = rs.getInt("advertencias");
            Morador m = new Morador(id, nome, email, senha, apartamento == null ? "" : apartamento);
            m.setAdvertencias(advertencias);
            u = m;
        }
        u.setAtivo(ativo);
        return u;
    }

    public static Usuario getUsuarioLogado()       { return usuarioLogado; }
    public static void setUsuarioLogado(Usuario u) { usuarioLogado = u; }

    public void logout() { usuarioLogado = null; }
}
