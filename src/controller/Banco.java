package controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Banco {

    private static final String URL    = "jdbc:mysql://localhost:3306/smartbooking?useSSL=false&serverTimezone=UTC&useUnicode=true&characterEncoding=UTF-8";
    private static final String USUARIO = "root";
    private static final String SENHA   = "1234";

    private static Connection conexao;

    private Banco() {}

    public static Connection getConexao() throws SQLException {
        try {
            if (conexao == null || conexao.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conexao = DriverManager.getConnection(URL, USUARIO, SENHA);
            }
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                "Driver MySQL nao encontrado.\n" +
                "Adicione o arquivo mysql-connector-j-X.X.X.jar\n" +
                "em Project > Properties > Libraries > Add JAR/Folder."
            );
        }
        return conexao;
    }

    public static void fechar() {
        if (conexao != null) {
            try { conexao.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
    }
}
