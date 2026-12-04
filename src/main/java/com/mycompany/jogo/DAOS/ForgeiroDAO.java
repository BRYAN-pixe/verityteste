package com.mycompany.jogo.DAOS;

import com.mycompany.jogo.DAOS.utils.Conexao;
import com.mycompany.jogo.classes.Forgeiro;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.sql.SQLException;

/**
 *
 * @author Bryan
 */
public class ForgeiroDAO {
    String url = "jdbc:postgresql://localhost:5432/jogo"; // URL do banco de dados
        String usuario = "postgres"; // Nome de usuário do PostgreSQL
        String senha = "postgres"; // Senha do PostgreSQL
    
        public void inserirforgeiro (Forgeiro forgeiro) throws SQLException{
            
        String sql = "INSERT INTO forgeiro(nome, larp, classe, nivel, forca, velocidade, capacidade, energia, genero ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
       Conexao conexao = new Conexao();
        
            Connection connection =  conexao.conectar();
            PreparedStatement stmt = connection.prepareStatement(sql);
           
           stmt.setString(1, forgeiro.getNome());
           stmt.setDouble(2, forgeiro.getLarp());
           stmt.setString(3, forgeiro.getClasse());
           stmt.setDouble(4, forgeiro.getVelocidade());
           stmt.setDouble(5, forgeiro.getForca());
           stmt.setDouble(6, forgeiro.getCapacidade());
           stmt.setDouble(7, forgeiro.getEnergia());
           stmt.setInt(8, forgeiro.getNivel());
           stmt.setString(9, forgeiro.getGenero());
          
         
            
            int linhasAfetadas = stmt.executeUpdate();
            
            if (linhasAfetadas > 0){
                System.out.println("Forgeiro cadastrado com sucesso!!");}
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
                
        String sql = "DELETE forgeiro where id=?";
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
                rs.getDouble("velocidade"),
                rs.getDouble("forca"),
                rs.getDouble("capacidade"),
                rs.getDouble("energia"),
                rs.getString("genero")
                );
                Listaforgeiro.add(forgeiro);
            }
            return Listaforgeiro;
                    
            
           
         
    
    }

}