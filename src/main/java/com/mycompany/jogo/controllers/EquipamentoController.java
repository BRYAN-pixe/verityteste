package com.mycompany.jogo.controllers;

import com.mycompany.jogo.DAOS.EquipamentoDAO;
import com.mycompany.jogo.classes.Equipamento;
import com.mycompany.jogo.classes.Forgeiro;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Bryan
 */
public class EquipamentoController {
         EquipamentoDAO dao = new EquipamentoDAO();
   
    
    public void inserirequipamento(String nome_equi,  int nivel_equi, String tipo, double durabilidade, int encantamento, int dono){
        Equipamento equipamento = new Equipamento( nome_equi, nivel_equi, tipo, durabilidade, encantamento, dono );
        
           try {
               
        dao.inserirequipamento(equipamento);
        
        }catch(SQLException e) {
           
            System.out.println(e);
        } 
    }
  public void editarequipamento (int id_equi, String nome_equi){
        Equipamento equipamento = new Equipamento (nome_equi, id_equi );
        try{
        dao.editarequipamento(equipamento);
        }catch(SQLException e) {
            System.out.println(e);
        } 
       
    }
  public void deletarequipamento (int id){
  
        try{
        dao.deletarequipamento(id);
        }catch(SQLException e) {
            System.out.println(e);
        } 
       
    }
       
    
    public List<Equipamento> listarPorDono(int dono){
        try{
            return dao.listarPorDono(dono);
        }catch(SQLException e) {
            System.out.println(e);
            return new ArrayList<>();
        }
    }

    public void Listagem(){
        
        
       try{  
    List<Equipamento> lista = dao.Listagem();
       for(Equipamento a : lista){
           System.out.println(a);
       }
      
       }catch(SQLException e) {
           
            System.out.println(e);
        } 
}
}
