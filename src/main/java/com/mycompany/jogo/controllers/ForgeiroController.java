package com.mycompany.jogo.controllers;


import com.mycompany.jogo.DAOS.ForgeiroDAO;
import com.mycompany.jogo.classes.Encantamento;
import com.mycompany.jogo.classes.Equipamento;
import com.mycompany.jogo.classes.Forgeiro;
import com.mycompany.jogo.classes.OfertaLoja;
import com.mycompany.jogo.classes.Rocha;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 *
 * @author Bryan
 */
public class ForgeiroController {
     public static final int ROCHAS_PARA_FORJAR = 3;
     public static final int MADEIRA_PARA_FORJAR = 10;
     public static final double PRECO_MADEIRA = 1.0;
     public static final int MADEIRA_COMPRADA = 5;
     public static final int PRECO_MADEIRA5 = 10;
     public static final int PRECO_ENCANTAMENTO = 200;

     ForgeiroDAO dao = new ForgeiroDAO();

    public ForgeiroController() {
    }
   
   public void inserirforgeiro(String nome, double larp, String classe, int nivel, double velocidade,  double forca, double capacidade, double energia, String genero){
    Forgeiro forgeiro = new Forgeiro(nome, larp, classe, nivel, forca, velocidade, capacidade, energia, genero);
    
        
           try {
               
        dao.inserirforgeiro(forgeiro);
        
        }catch(SQLException e) {
           
            System.out.println(e);
        } 
    }
  public void editarforgeiro (int id, String nome){
        Forgeiro forgeiro = new Forgeiro (nome, id);
        try{
        dao.editarforgeiro(forgeiro);
        }catch(SQLException e) {
            System.out.println(e);
        } 
       
    }
  public void deletarforgeiro (int id){
  
        try{
        dao.deletarforgeiro(id);
        }catch(SQLException e) {
            System.out.println(e);
        } 
       
    }
       
    
    public Map<String, Integer> listarInventario(int idForgeiro){
        try{
            return dao.listarInventario(idForgeiro);
        }catch(SQLException e) {
            System.out.println(e);
            return new HashMap<>();
        }
    }

    public boolean venderDoInventario(int idForgeiro, Rocha rocha, int quantidade){
        try{
            return dao.venderDoInventario(idForgeiro, rocha, quantidade);
        }catch(SQLException e) {
            System.out.println(e);
            return false;
        }
    }
    public boolean venderMadeira(int idForgeiro, int quantidade){
    try{
        return dao.venderMadeira(idForgeiro, quantidade, PRECO_MADEIRA);
    }catch(SQLException e) {
        System.out.println(e);
        return false;
    }
}

    public boolean forjar(int idForgeiro, Rocha rocha, String tipo){
        try{
            return dao.forjar(idForgeiro, rocha, tipo, ROCHAS_PARA_FORJAR, MADEIRA_PARA_FORJAR);
        }catch(SQLException e) {
            System.out.println(e);
            return false;
        }
    }
    public boolean comprarMadeira(int idForgeiro){
        try{
            return dao.comprarMadeira(idForgeiro, MADEIRA_COMPRADA, PRECO_MADEIRA5);
        }catch(SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    /** Preço da poção mágica para o personagem: (10 * nível) - velocidade; -1 se não achar. */
    public double custoPocao(int idForgeiro){
        try{
            return dao.custoPocao(idForgeiro);
        }catch(SQLException e) {
            System.out.println(e);
            return -1;
        }
    }

    public boolean comprarPocao(int idForgeiro, double preco){
        try{
            return dao.comprarPocao(idForgeiro, preco);
        }catch(SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    /** Recarrega o personagem do banco (nível e status novos). */
    public Forgeiro buscar(int idForgeiro){
        for (Forgeiro f : listar()) {
            if (f.getId() == idForgeiro) {
                return f;
            }
        }
        return null;
    }

    public boolean comprarEquipamento(int idForgeiro, OfertaLoja oferta){
        try{
            return dao.comprarEquipamento(idForgeiro, oferta.getEquipamento(), oferta.getPreco());
        }catch(SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    public Encantamento.Resultado encantar(int idForgeiro, Equipamento equipamento, Encantamento encantamento, String novoTipo){
        try{
            return dao.encantar(idForgeiro, equipamento.getId_equi(), encantamento, novoTipo, PRECO_ENCANTAMENTO);
        }catch(SQLException e) {
            System.out.println(e);
            return Encantamento.Resultado.ERRO;
        }
    }

    public List<Forgeiro> listar(){
        try{
            return dao.Listagem();
        }catch(SQLException e) {
            System.out.println(e);
            return new ArrayList<>();
        }
    }

    public void Listagem(){
        
        
       try{  
    List<Forgeiro> lista = dao.Listagem();
       for(Forgeiro a : lista){
           System.out.println(a);
       }
      
       }catch(SQLException e) {
           
            System.out.println(e);
        } 
}
    public void uparf(int id, int nivel){
        Forgeiro forgeiro = new Forgeiro (nivel, id);
        try{
        dao.uparforgeiro(forgeiro);
        }catch(SQLException e) {
            System.out.println(e);
        } 
    }
    public void uparl(int id, int nivel){
        Forgeiro forgeiro = new Forgeiro (nivel, id);
        try{
        dao.uparlenhador(forgeiro);
        }catch(SQLException e) {
            System.out.println(e);
        } 
    }
    public void uparm(int id, int nivel){
        Forgeiro forgeiro = new Forgeiro (nivel, id);
        try{
        dao.uparminerador(forgeiro);
        }catch(SQLException e) {
            System.out.println(e);
        } 
    }
    public boolean pagarAluguel(int idForgeiro, double valor) {
    try {
        return dao.pagarAluguel(idForgeiro, valor);
    } catch (SQLException e) {
        System.out.println(e);
        return false;
    }
}

public int buscarDia(int idForgeiro) {
    try {
        return dao.buscarDia(idForgeiro);
    } catch (SQLException e) {
        System.out.println(e);
        return 1;
    }
}

public void salvarDia(int idForgeiro, int dia) {
    try {
        dao.salvarDia(idForgeiro, dia);
    } catch (SQLException e) {
        System.out.println(e);
    }
}
    
    }