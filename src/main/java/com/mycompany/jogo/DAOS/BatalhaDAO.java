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
}
