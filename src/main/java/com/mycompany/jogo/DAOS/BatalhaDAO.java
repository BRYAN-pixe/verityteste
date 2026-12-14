package com.mycompany.jogo.DAOS;

import com.mycompany.jogo.DAOS.utils.Conexao;
import com.mycompany.jogo.classes.Rocha;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class BatalhaDAO {

 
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

 
    public static String sqlGuardarNoInventario(Rocha rocha) throws SQLException {
        String coluna = rocha.getColuna();
        
        if (!coluna.matches("[a-z]+")) {
            throw new SQLException("Nome de rocha inválido para o inventário: " + rocha.getNome_roc());
        }
        return "INSERT INTO inventario (id, " + coluna + ") VALUES (?, 1) "
             + "ON CONFLICT (id) DO UPDATE SET " + coluna + " = inventario." + coluna + " + 1";
    }

    public void guardarNoInventario(int idPersonagem, Rocha rocha) throws SQLException {
    guardarNoInventario(idPersonagem, rocha, 1);
}

/**
 * Guarda o minério sem deixar o total passar da capacidade do personagem
 * (o total vira igual à capacidade). Devolve quanto foi realmente guardado.
 */
public int guardarNoInventarioLimitado(int idPersonagem, Rocha rocha, int quantidade, int capacidade) throws SQLException {
    String coluna = rocha.getColuna();
    if (!coluna.matches("[a-z]+")) {
        throw new SQLException("Nome de rocha inválido para o inventário: " + rocha.getNome_roc());
    }
    try (Connection connection = new Conexao().conectar()) {
        connection.setAutoCommit(false);
        try {
            int atual = 0;
            try (PreparedStatement stmt = connection.prepareStatement(
                    "SELECT " + coluna + " FROM inventario WHERE id = ?")) {
                stmt.setInt(1, idPersonagem);
                try (java.sql.ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        atual = rs.getInt(1);
                    }
                }
            }
            // nunca reduz um estoque que já esteja acima da capacidade
            int novo = Math.max(atual, Math.min(atual + quantidade, capacidade));
            int guardado = novo - atual;
            if (guardado > 0) {
                String sql = "INSERT INTO inventario (id, " + coluna + ") VALUES (?, ?) "
                           + "ON CONFLICT (id) DO UPDATE SET " + coluna + " = ?";
                try (PreparedStatement stmt = connection.prepareStatement(sql)) {
                    stmt.setInt(1, idPersonagem);
                    stmt.setInt(2, novo);
                    stmt.setInt(3, novo);
                    stmt.executeUpdate();
                }
            }
            connection.commit();
            return guardado;
        } catch (SQLException e) {
            connection.rollback();
            if ("42P01".equals(e.getSQLState())) {
                throw new SQLException("Tabela inventario não encontrada. Execute o script inventario.sql no banco.", e);
            }
            if ("42703".equals(e.getSQLState())) {
                throw new SQLException("A tabela inventario não tem a coluna da rocha " + rocha.getNome_roc()
                        + ". Execute o script inventario.sql no banco.", e);
            }
            throw e;
        }
    }
}

public void guardarNoInventario(int idPersonagem, Rocha rocha, int quantidade) throws SQLException {
    String coluna = rocha.getColuna();
    if (!coluna.matches("[a-z]+")) {
        throw new SQLException("Nome de rocha inválido para o inventário: " + rocha.getNome_roc());
    }
    String sql = "INSERT INTO inventario (id, " + coluna + ") VALUES (?, ?) "
               + "ON CONFLICT (id) DO UPDATE SET " + coluna + " = inventario." + coluna + " + ?";

    try (Connection connection = new Conexao().conectar();
         PreparedStatement stmt = connection.prepareStatement(sql)) {
        stmt.setInt(1, idPersonagem);
        stmt.setInt(2, quantidade);
        stmt.setInt(3, quantidade);
        stmt.executeUpdate();
    } catch (SQLException e) {
        if ("42P01".equals(e.getSQLState())) {
            throw new SQLException("Tabela inventario não encontrada. Execute o script inventario.sql no banco.", e);
        }
        if ("42703".equals(e.getSQLState())) {
            throw new SQLException("A tabela inventario não tem a coluna da rocha " + rocha.getNome_roc()
                    + ". Execute o script inventario.sql no banco.", e);
        }
        throw e;
    }
}
    public void guardarMadeira(int idPersonagem, int quantidade) throws SQLException {
        String sql = "INSERT INTO inventario (id, madeira) VALUES (?, ?) "
                   + "ON CONFLICT (id) DO UPDATE SET madeira = inventario.madeira + ?";

        try (Connection connection = new Conexao().conectar();
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, idPersonagem);
            stmt.setInt(2, quantidade);
            stmt.setInt(3, quantidade);
            stmt.executeUpdate();
        } catch (SQLException e) {
            if ("42P01".equals(e.getSQLState())) {
                throw new SQLException("Tabela inventario não encontrada. Execute o script banco_jogo.sql no banco.", e);
            }
            if ("42703".equals(e.getSQLState())) {
                throw new SQLException("A tabela inventario não tem a coluna madeira. Execute o script banco_jogo.sql no banco.", e);
            }
            throw e;
        }
    }

    public void gastarDurabilidade(int idEquipamento, int quantidade) throws SQLException {
        String sql = "UPDATE equipamento SET durabilidade = GREATEST(durabilidade - ?, 0) WHERE id_equi = ?";

        try (Connection connection = new Conexao().conectar();
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, quantidade);
            stmt.setInt(2, idEquipamento);
            stmt.executeUpdate();
        }
    }
    public void excluirEquipamento(int idEquipamento) throws SQLException {
    String sql = "DELETE FROM equipamento WHERE id_equi = ?";

    try (Connection connection = new Conexao().conectar();
         PreparedStatement stmt = connection.prepareStatement(sql)) {
        stmt.setInt(1, idEquipamento);
        stmt.executeUpdate();
    }
}
}
