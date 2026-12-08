package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import model.Aluno;

/**
 * Responsável pelas operações de persistência de Aluno no banco de dados.
 */
public class AlunoDAO {

    private static final String SQL_INSERT =
            "INSERT INTO dbo.Aluno (nome, idade, peso, altura, objetivo) VALUES (?, ?, ?, ?, ?)";

    /**
     * Insere um novo aluno na tabela dbo.Aluno.
     */
    public void incluir(Aluno aluno) throws SQLException {
        try (Connection conn = Conexao.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(SQL_INSERT)) {

            stmt.setString(1, aluno.getNome());
            stmt.setInt(2, aluno.getIdade());
            stmt.setFloat(3, aluno.getPeso());
            stmt.setFloat(4, aluno.getAltura());
            stmt.setString(5, aluno.getObjetivo());

            stmt.executeUpdate();
        }
    }
}
