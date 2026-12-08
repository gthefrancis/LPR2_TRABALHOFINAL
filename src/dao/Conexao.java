package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Fábrica de conexões JDBC para o Microsoft SQL Server.
 */
public class Conexao {

    private static final String SERVIDOR = "localhost";
    private static final String PORTA = "1433";
    private static final String BANCO = "AcademiaDB";
    private static final String USUARIO = "sa";
    private static final String SENHA = "sua_senha_aqui";

    private static final String URL =
            "jdbc:sqlserver://" + SERVIDOR + ":" + PORTA
            + ";databaseName=" + BANCO
            + ";encrypt=true;trustServerCertificate=true;";

    private Conexao() {
    }

    /**
     * Abre e retorna uma conexão ativa com o SQL Server.
     * Caso utilize autenticação do Windows, substitua por:
     * "...;integratedSecurity=true;" na URL e chame DriverManager.getConnection(URL).
     */
    public static Connection obterConexao() throws SQLException {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                    "Driver JDBC do SQL Server não encontrado. Adicione o mssql-jdbc-*.jar na pasta lib.",
                    e
            );
        }
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}
