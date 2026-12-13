package com.mycompany.jogo.DAOS;

import com.mycompany.jogo.DAOS.utils.Conexao;
import com.mycompany.jogo.classes.Encantamento;
import com.mycompany.jogo.classes.Equipamento;
import com.mycompany.jogo.classes.Forgeiro;
import com.mycompany.jogo.classes.Rocha;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.sql.SQLException;

/**
 *
 * @author Bryan
 */
public class ForgeiroDAO {
    String url = "jdbc:postgresql://localhost:5432/jogo"; // URL do banco de dados
        String usuario = "postgres"; // Nome de usuário do PostgreSQL
        String senha = "postgresql"; // Senha do PostgreSQL
    
        public void inserirforgeiro (Forgeiro forgeiro) throws SQLException{
            
        String sql = "INSERT INTO forgeiro(nome, larp, classe, nivel, forca, velocidade, capacidade, energia, genero ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?) RETURNING id";
       Conexao conexao = new Conexao();
        
            Connection connection =  conexao.conectar();
            PreparedStatement stmt = connection.prepareStatement(sql);
           
           stmt.setString(1, forgeiro.getNome());
           stmt.setDouble(2, forgeiro.getLarp());
           stmt.setString(3, forgeiro.getClasse());
           stmt.setInt(4, forgeiro.getNivel());
           stmt.setDouble(5, forgeiro.getForca());
           stmt.setDouble(6, forgeiro.getVelocidade());
           stmt.setDouble(7, forgeiro.getCapacidade());
           stmt.setDouble(8, forgeiro.getEnergia());
           stmt.setString(9, forgeiro.getGenero());
          
         
            
            ResultSet rs = stmt.executeQuery();   
            
            if (rs.next()){
                System.out.println("Forgeiro cadastrado com sucesso!!");
                criarInventario(connection, rs.getInt(1));}
            }

        public Map<String, Integer> listarInventario(int idForgeiro) throws SQLException{
            Map<String, Integer> inventario = new HashMap<>();
            String sql = "SELECT * FROM inventario WHERE id = ?";

            try (Connection connection = new Conexao().conectar();
                 PreparedStatement stmt = connection.prepareStatement(sql)) {
                stmt.setInt(1, idForgeiro);

                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        ResultSetMetaData colunas = rs.getMetaData();
                        for (int i = 1; i <= colunas.getColumnCount(); i++) {
                            String coluna = colunas.getColumnName(i).toLowerCase();
                            if (!coluna.equals("id")) {
                                inventario.put(coluna, rs.getInt(i));
                            }
                        }
                    }
                }
            }
            return inventario;
        }

        
        private static String colunaDe(Rocha rocha) throws SQLException{
            String coluna = rocha.getColuna();
            if (!coluna.matches("[a-z]+")) {
                throw new SQLException("Nome de rocha inválido para o inventário: " + rocha.getNome_roc());
            }
            return coluna;
        }

        public static String sqlVenderDoInventario(Rocha rocha) throws SQLException{
            String coluna = colunaDe(rocha);
            return "UPDATE inventario SET " + coluna + " = " + coluna + " - ?, dinheiro = dinheiro + ? WHERE id = ? AND " + coluna + " >= ?";
        }

        public boolean venderDoInventario(int idForgeiro, Rocha rocha, int quantidade) throws SQLException{
            if (quantidade <= 0) {
                return false;
            }
            String sql = sqlVenderDoInventario(rocha);

            try (Connection connection = new Conexao().conectar();
                 PreparedStatement stmt = connection.prepareStatement(sql)) {
                stmt.setInt(1, quantidade);
                stmt.setDouble(2, rocha.valorDe(quantidade));
                stmt.setInt(3, idForgeiro);
                stmt.setInt(4, quantidade);
                return stmt.executeUpdate() > 0;
            }
        }

        public static String sqlForjarGastar(Rocha rocha) throws SQLException{
            String coluna = colunaDe(rocha);
            return "UPDATE inventario SET " + coluna + " = " + coluna + " - ?, madeira = madeira - ? WHERE id = ? AND " + coluna + " >= ? AND madeira >= ?";
        }

        public boolean forjar(int idForgeiro, Rocha rocha, String tipo, int qtdRocha, int qtdMadeira) throws SQLException{
            String gastar = sqlForjarGastar(rocha);
            String criar = "INSERT INTO equipamento( nome_equi, nivel_equi, tipo, durabilidade, encantamento, dono ) VALUES (?, ?, ?, ?, ?, ?)";
            Equipamento novo = rocha.criarEquipamento(tipo, idForgeiro);

            try (Connection connection = new Conexao().conectar()) {
                connection.setAutoCommit(false);
                try {
                    try (PreparedStatement stmt = connection.prepareStatement(gastar)) {
                        stmt.setInt(1, qtdRocha);
                        stmt.setInt(2, qtdMadeira);
                        stmt.setInt(3, idForgeiro);
                        stmt.setInt(4, qtdRocha);
                        stmt.setInt(5, qtdMadeira);
                        if (stmt.executeUpdate() == 0) {
                            connection.rollback();
                            return false;
                        }
                    }
                    try (PreparedStatement stmt = connection.prepareStatement(criar)) {
                        stmt.setString(1, novo.getNome_equi());
                        stmt.setInt(2, novo.getNivel_equi());
                        stmt.setString(3, novo.getTipo());
                        stmt.setDouble(4, novo.getDurabilidade());
                        stmt.setInt(5, novo.getEncantamento());
                        stmt.setInt(6, novo.getDono());
                        stmt.executeUpdate();
                    }
                    connection.commit();
                    return true;
                } catch (SQLException e) {
                    connection.rollback();
                    throw e;
                }
            }
        }
         private static final String SQL_CRIAR_EQUIPAMENTO = "INSERT INTO equipamento( nome_equi, nivel_equi, tipo, durabilidade, encantamento, dono ) VALUES (?, ?, ?, ?, ?, ?)";

        private static void inserirEquipamento(Connection connection, Equipamento novo) throws SQLException{
            try (PreparedStatement stmt = connection.prepareStatement(SQL_CRIAR_EQUIPAMENTO)) {
                stmt.setString(1, novo.getNome_equi());
                stmt.setInt(2, novo.getNivel_equi());
                stmt.setString(3, novo.getTipo());
                stmt.setDouble(4, novo.getDurabilidade());
                stmt.setInt(5, novo.getEncantamento());
                stmt.setInt(6, novo.getDono());
                stmt.executeUpdate();
            }
        }

        /** Custo da poção mágica: (10 * nível) - velocidade, nunca abaixo de zero. */
        public double custoPocao(int idForgeiro) throws SQLException{
            String sql = "SELECT nivel, velocidade FROM forgeiro WHERE id = ?";
            try (Connection connection = new Conexao().conectar();
                 PreparedStatement stmt = connection.prepareStatement(sql)) {
                stmt.setInt(1, idForgeiro);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (!rs.next()) {
                        return -1;
                    }
                    return Math.max(15.0 * rs.getInt("nivel") - rs.getDouble("velocidade"), 0);
                }
            }
        }

        /** Paga a poção e sobe 1 nível com os ganhos da classe do personagem, na mesma transação. */
        public boolean comprarPocao(int idForgeiro, double preco) throws SQLException{
            String pagar = "UPDATE inventario SET dinheiro = dinheiro - ? WHERE id = ? AND dinheiro >= ?";
            try (Connection connection = new Conexao().conectar()) {
                connection.setAutoCommit(false);
                try {
                    String classe;
                    try (PreparedStatement stmt = connection.prepareStatement("SELECT classe FROM forgeiro WHERE id = ?")) {
                        stmt.setInt(1, idForgeiro);
                        try (ResultSet rs = stmt.executeQuery()) {
                            if (!rs.next()) {
                                connection.rollback();
                                return false;
                            }
                            classe = rs.getString("classe");
                        }
                    }
                    try (PreparedStatement stmt = connection.prepareStatement(pagar)) {
                        stmt.setDouble(1, preco);
                        stmt.setInt(2, idForgeiro);
                        stmt.setDouble(3, preco);
                        if (stmt.executeUpdate() == 0) {
                            connection.rollback();
                            return false;
                        }
                    }
                    try (PreparedStatement stmt = connection.prepareStatement(sqlSubirNivel(classe))) {
                        stmt.setInt(1, idForgeiro);
                        stmt.executeUpdate();
                    }
                    connection.commit();
                    return true;
                } catch (SQLException e) {
                    connection.rollback();
                    throw e;
                }
            }
        }

        /** Mesmos ganhos por nível de uparlenhador / uparminerador / uparforgeiro. */
        static String sqlSubirNivel(String classe){
            if ("Lenhador".equalsIgnoreCase(classe)) {
                return "UPDATE forgeiro SET nivel=nivel+1, energia=energia+5, capacidade=capacidade+1, forca=forca+4, larp=larp+1, velocidade=velocidade+3 WHERE id=?";
            }
            if ("Minerador".equalsIgnoreCase(classe)) {
                return "UPDATE forgeiro SET nivel=nivel+1, energia=energia+6, capacidade=capacidade+1, forca=forca+3, larp=larp+2, velocidade=velocidade+2 WHERE id=?";
            }
            return "UPDATE forgeiro SET nivel=nivel+1, energia=energia+5, capacidade=capacidade+2, forca=forca+2, larp=larp+2, velocidade=velocidade+3 WHERE id=?";
        }

        public boolean comprarMadeira(int idForgeiro, int quantidade, double preco) throws SQLException{
            String sql = "UPDATE inventario SET dinheiro = dinheiro - ?, madeira = madeira + ? WHERE id = ? AND dinheiro >= ?";

            try (Connection connection = new Conexao().conectar();
                 PreparedStatement stmt = connection.prepareStatement(sql)) {
                stmt.setDouble(1, preco);
                stmt.setInt(2, quantidade);
                stmt.setInt(3, idForgeiro);
                stmt.setDouble(4, preco);
                return stmt.executeUpdate() > 0;
            }
        }

        public boolean comprarEquipamento(int idForgeiro, Equipamento novo, double preco) throws SQLException{
            String pagar = "UPDATE inventario SET dinheiro = dinheiro - ? WHERE id = ? AND dinheiro >= ?";

            try (Connection connection = new Conexao().conectar()) {
                connection.setAutoCommit(false);
                try {
                    try (PreparedStatement stmt = connection.prepareStatement(pagar)) {
                        stmt.setDouble(1, preco);
                        stmt.setInt(2, idForgeiro);
                        stmt.setDouble(3, preco);
                        if (stmt.executeUpdate() == 0) {
                            connection.rollback();
                            return false;
                        }
                    }
                    inserirEquipamento(connection, novo);
                    connection.commit();
                    return true;
                } catch (SQLException e) {
                    connection.rollback();
                    throw e;
                }
            }
        }

        public static String sqlEncantar(Encantamento encantamento){
            String alteracao;
            switch (encantamento) {
                case NIVEL:
                    alteracao = "nivel_equi = nivel_equi + 1";
                    break;
                case DURABILIDADE:
                    alteracao = "durabilidade = durabilidade * 2";
                    break;
                default:
                    alteracao = "tipo = ?";
                    break;
            }
            return "UPDATE equipamento SET " + alteracao + ", encantamento = " + encantamento.getCodigo()
                 + " WHERE id_equi = ? AND dono = ? AND COALESCE(encantamento, 0) = 0";
        }

        public Encantamento.Resultado encantar(int idForgeiro, int idEquipamento, Encantamento encantamento, String novoTipo, double preco) throws SQLException{
            String pagar = "UPDATE inventario SET dinheiro = dinheiro - ? WHERE id = ? AND dinheiro >= ?";

            try (Connection connection = new Conexao().conectar()) {
                connection.setAutoCommit(false);
                try {
                    try (PreparedStatement stmt = connection.prepareStatement(sqlEncantar(encantamento))) {
                        int i = 1;
                        if (encantamento == Encantamento.TIPO) {
                            stmt.setString(i++, novoTipo);
                        }
                        stmt.setInt(i++, idEquipamento);
                        stmt.setInt(i, idForgeiro);
                        if (stmt.executeUpdate() == 0) {
                            connection.rollback();
                            return Encantamento.Resultado.JA_ENCANTADO;
                        }
                    }
                    try (PreparedStatement stmt = connection.prepareStatement(pagar)) {
                        stmt.setDouble(1, preco);
                        stmt.setInt(2, idForgeiro);
                        stmt.setDouble(3, preco);
                        if (stmt.executeUpdate() == 0) {
                            connection.rollback();
                            return Encantamento.Resultado.SEM_DINHEIRO;
                        }
                    }
                    connection.commit();
                    return Encantamento.Resultado.SUCESSO;
                } catch (SQLException e) {
                    connection.rollback();
                    throw e;
                }
            }
        }

        private void criarInventario(Connection connection, int idForgeiro){
            String sql = "INSERT INTO inventario (id) VALUES (?) ON CONFLICT (id) DO NOTHING";
            try (PreparedStatement stmt = connection.prepareStatement(sql)) {
                stmt.setInt(1, idForgeiro);
                stmt.executeUpdate();
            } catch (SQLException e) {
                System.out.println("Não foi possível criar o inventário: " + e.getMessage());
            }
        }
        
        public void editarforgeiro (Forgeiro forgeiro) throws SQLException{
                
        String sql = "UPDATE forgeiro set nome=? where id=?";
       Conexao conexao = new Conexao();
        
            Connection connection =  conexao.conectar();
            PreparedStatement stmt = connection.prepareStatement(sql);
           
           stmt.setString(1, forgeiro.getNome());
           stmt.setInt(2, forgeiro.getId());
         
            
            int linhasAfetadas = stmt.executeUpdate();
            
            if (linhasAfetadas > 0){
                System.out.println("Forgeiro atualizado com sucesso!!");}
            }
        
        public void deletarforgeiro (int id) throws SQLException{
                
        String sql = "DELETE FROM forgeiro where id=?";
       Conexao conexao = new Conexao();
        
            Connection connection =  conexao.conectar();
            PreparedStatement stmt = connection.prepareStatement(sql);
           
    
           stmt.setInt(1, id);
        
         
            
            int linhasAfetadas = stmt.executeUpdate();
            
            if (linhasAfetadas > 0){
                System.out.println("Forgeiro deletado com sucesso!!");}
            else {
            System.out.println("Nenhum forgeiro foi encontrado com o ID: " + id);
        }
            }

        
         public  List<Forgeiro> Listagem() throws SQLException{
             String sql = "SELECT * FROM forgeiro";
            List<Forgeiro> Listaforgeiro = new ArrayList<>();
            Conexao conexao = new Conexao();
        
            Connection connection =  conexao.conectar();
            PreparedStatement stmt = connection.prepareStatement(sql);
           
           
            ResultSet rs = stmt.executeQuery();
            while (rs.next()){
                Forgeiro forgeiro = new Forgeiro(  
                rs.getString("nome"),
                rs.getInt("id"),
                rs.getDouble("larp"),
                rs.getString("classe"),
                rs.getInt("nivel"),
                rs.getDouble("forca"),
                rs.getDouble("velocidade"),
                rs.getDouble("capacidade"),
                rs.getDouble("energia"),
                rs.getString("genero")
                );
                Listaforgeiro.add(forgeiro);
            }
            return Listaforgeiro;
                    
    
    }
         public boolean venderMadeira(int idForgeiro, int quantidade, double precoUnitario) throws SQLException {
    if (quantidade <= 0) {
        return false;
    }
    String sql = "UPDATE inventario SET madeira = madeira - ?, dinheiro = dinheiro + ? "
               + "WHERE id = ? AND madeira >= ?";

    try (Connection connection = new Conexao().conectar();
         PreparedStatement stmt = connection.prepareStatement(sql)) {
        stmt.setInt(1, quantidade);
        stmt.setDouble(2, precoUnitario * quantidade);
        stmt.setInt(3, idForgeiro);
        stmt.setInt(4, quantidade);
        return stmt.executeUpdate() > 0;
    }
}
         public void uparforgeiro (Forgeiro forgeiro) throws SQLException{
                
        String sql = "UPDATE forgeiro set nivel=nivel+1, energia=energia+5, capacidade=capacidade+2, forca=forca+2, larp=larp+2, velocidade=velocidade+2 where id=?";
       Conexao conexao = new Conexao();
        
            Connection connection =  conexao.conectar();
            PreparedStatement stmt = connection.prepareStatement(sql);
           
           stmt.setInt(1, forgeiro.getNivel());
           stmt.setInt(2, forgeiro.getId());
         
            
            int linhasAfetadas = stmt.executeUpdate();
            
            if (linhasAfetadas > 0){
                System.out.println("Forgeiro evoluido com sucesso!!");}
            }
         public void uparlenhador (Forgeiro forgeiro) throws SQLException{
                
        String sql = "UPDATE forgeiro set nivel=nivel+1, energia=energia+4, capacidade=capacidade+1, forca=forca+3, larp=larp+1, velocidade=velocidade+4 where id=?";
       Conexao conexao = new Conexao();
        
            Connection connection =  conexao.conectar();
            PreparedStatement stmt = connection.prepareStatement(sql);
           
           stmt.setInt(1, forgeiro.getNivel());
           stmt.setInt(2, forgeiro.getId());
         
            
            int linhasAfetadas = stmt.executeUpdate();
            
            if (linhasAfetadas > 0){
                System.out.println("Forgeiro evoluido com sucesso!!");}
            }
         public void uparminerador (Forgeiro forgeiro) throws SQLException{
                
        String sql = "UPDATE forgeiro set nivel=nivel+1, energia=energia+6, capacidade=capacidade+1, forca=forca+3, larp=larp+2, velocidade=velocidade+2 where id=?";
       Conexao conexao = new Conexao();
        
            Connection connection =  conexao.conectar();
            PreparedStatement stmt = connection.prepareStatement(sql);
           
           stmt.setInt(1, forgeiro.getNivel());
           stmt.setInt(2, forgeiro.getId());
         
            
            int linhasAfetadas = stmt.executeUpdate();
            
            if (linhasAfetadas > 0){
                System.out.println("Forgeiro evoluido com sucesso!!");}
            }
         public boolean pagarAluguel(int idForgeiro, double valor) throws SQLException {
    String sql = "UPDATE inventario SET dinheiro = dinheiro - ? WHERE id = ? AND dinheiro >= ?";

    try (Connection connection = new Conexao().conectar();
         PreparedStatement stmt = connection.prepareStatement(sql)) {
        stmt.setDouble(1, valor);
        stmt.setInt(2, idForgeiro);
        stmt.setDouble(3, valor);
        return stmt.executeUpdate() > 0;
    }
}

/** Cria a coluna "dia" se ela ainda não existir. */
private void garantirColunaDia(Connection connection) throws SQLException {
    try (PreparedStatement stmt = connection.prepareStatement(
            "ALTER TABLE forgeiro ADD COLUMN IF NOT EXISTS dia INTEGER NOT NULL DEFAULT 1")) {
        stmt.execute();
    }
}

public int buscarDia(int idForgeiro) throws SQLException {
    try (Connection connection = new Conexao().conectar()) {
        garantirColunaDia(connection);
        try (PreparedStatement stmt = connection.prepareStatement("SELECT dia FROM forgeiro WHERE id = ?")) {
            stmt.setInt(1, idForgeiro);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? Math.max(rs.getInt("dia"), 1) : 1;
            }
        }
    }
}

public void salvarDia(int idForgeiro, int dia) throws SQLException {
    try (Connection connection = new Conexao().conectar()) {
        garantirColunaDia(connection);
        try (PreparedStatement stmt = connection.prepareStatement("UPDATE forgeiro SET dia = ? WHERE id = ?")) {
            stmt.setInt(1, dia);
            stmt.setInt(2, idForgeiro);
            stmt.executeUpdate();
        }
    }
}

}