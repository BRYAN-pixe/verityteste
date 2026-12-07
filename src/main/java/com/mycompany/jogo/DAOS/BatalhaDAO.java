package com.mycompany.jogo.DAOS;

import com.mycompany.jogo.DAOS.utils.Conexao;
import com.mycompany.jogo.classes.Rocha;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Acesso ao banco para a batalha de mineração.
 *
 * @author SAMSUNG
 */
public class BatalhaDAO {

    /**
     * Retorna um registro por minério (o de menor tamanho), mesmo que a tabela
     * tenha linhas repetidas do mesmo nome.
     */
    public List<Rocha> listarRochas() throws SQLException {
        String sql = "SELECT DISTINCT ON (nome_roc) nome_roc, tamanho, dureza, quantidade, valor "
                   + "FROM rocha ORDER BY nome_roc, tamanho";
        List<Rocha> lista = new ArrayList<>();

        try (Connection connection = new Conexao().conectar();
             PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Rocha rocha = new Rocha(
                        rs.getString("nome_roc"),
                        rs.getDouble("tamanho"),
                        rs.getDouble("dureza"),
                        rs.getDouble("quantidade"),
                        rs.getDouble("valor"));
                lista.add(rocha);
            }
        }
        return lista;
    }

    /**
     * SQL que soma 1 na coluna da rocha, na linha do personagem (id = id do forgeiro).
     * Se a linha ainda não existir, ela é criada com as outras rochas em 0.
     * O nome da coluna vem da rocha e só aceita letras, então não há risco de injeção de SQL.
     */
    public static String sqlGuardarNoInventario(Rocha rocha) throws SQLException {
        String coluna = rocha.getColuna();
        if (!coluna.matches("[a-z]+")) {
            throw new SQLException("Nome de rocha inválido para o inventário: " + rocha.getNome_roc());
        }
        return "INSERT INTO inventario (id, " + coluna + ") VALUES (?, 1) "
             + "ON CONFLICT (id) DO UPDATE SET " + coluna + " = inventario." + coluna + " + 1";
    }

    /** Coloca 1 unidade da rocha no inventário do personagem. A tabela vem do script inventario.sql. */
    public void guardarNoInventario(int idPersonagem, Rocha rocha) throws SQLException {
        String sql = sqlGuardarNoInventario(rocha);

        try (Connection connection = new Conexao().conectar();
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, idPersonagem);
            stmt.executeUpdate();
        } catch (SQLException e) {
            if ("42P01".equals(e.getSQLState())) {   // tabela inexistente
                throw new SQLException("Tabela inventario não encontrada. Execute o script inventario.sql no banco.", e);
            }
            if ("42703".equals(e.getSQLState())) {   // coluna inexistente
                throw new SQLException("A tabela inventario não tem a coluna da rocha " + rocha.getNome_roc()
                        + ". Execute o script inventario.sql no banco.", e);
            }
            throw e;
        }
    }
}
