package com.mycompany.jogo.controllers;


import com.mycompany.jogo.DAOS.RochaDAO;
import com.mycompany.jogo.classes.Rocha;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Bryan
 */
public class RochaController {
       RochaDAO dao = new RochaDAO();
   
    // rochas criadas ****************************************
public void insPedra(){
    Rocha rocha = new Rocha();
    rocha.setNome_roc("Pedra");
    rocha.setTamanho(1);
    rocha.setDureza(0);
    rocha.setQuantidade(4);
    rocha.setValor(2);
    rocha.setMaterial(1);

    try{
        dao.inserirrocha(rocha);
    }catch(SQLException e) {
        System.out.println(e);
    }
}

public void insFerro(){
    Rocha rocha = new Rocha();
    rocha.setNome_roc("Ferro");
    rocha.setTamanho(1);
    rocha.setDureza(1);
    rocha.setQuantidade(4);
    rocha.setValor(4);
    rocha.setMaterial(2);

    try{
        dao.inserirrocha(rocha);
    }catch(SQLException e) {
        System.out.println(e);
    }
}

public void insPrata(){
    Rocha rocha = new Rocha();
    rocha.setNome_roc("Prata");
    rocha.setTamanho(1);
    rocha.setDureza(1);
    rocha.setQuantidade(4);
    rocha.setValor(6);
    rocha.setMaterial(3);

    try{
        dao.inserirrocha(rocha);
    }catch(SQLException e) {
        System.out.println(e);
    }
}

public void insOuro(){
    Rocha rocha = new Rocha();
    rocha.setNome_roc("Ouro");
    rocha.setTamanho(1);
    rocha.setDureza(2);
    rocha.setQuantidade(3);
    rocha.setValor(8);
    rocha.setMaterial(4);

    try{
        dao.inserirrocha(rocha);
    }catch(SQLException e) {
        System.out.println(e);
    }
}

public void insPlatina(){
    Rocha rocha = new Rocha();
    rocha.setNome_roc("Platina");
    rocha.setTamanho(1);
    rocha.setDureza(2);
    rocha.setQuantidade(3);
    rocha.setValor(10);
    rocha.setMaterial(5);

    try{
        dao.inserirrocha(rocha);
    }catch(SQLException e) {
        System.out.println(e);
    }
}

public void insRubi(){
    Rocha rocha = new Rocha();
    rocha.setNome_roc("Rubi");
    rocha.setTamanho(1);
    rocha.setDureza(3);
    rocha.setQuantidade(3);
    rocha.setValor(12);
    rocha.setMaterial(6);

    try{
        dao.inserirrocha(rocha);
    }catch(SQLException e) {
        System.out.println(e);
    }
}

public void insGeloide(){
    Rocha rocha = new Rocha();
    rocha.setNome_roc("Geloide");
    rocha.setTamanho(1);
    rocha.setDureza(3);
    rocha.setQuantidade(3);
    rocha.setValor(14);
    rocha.setMaterial(7);

    try{
        dao.inserirrocha(rocha);
    }catch(SQLException e) {
        System.out.println(e);
    }
}

public void insEsmeralda(){
    Rocha rocha = new Rocha();
    rocha.setNome_roc("Esmeralda");
    rocha.setTamanho(1);
    rocha.setDureza(4);
    rocha.setQuantidade(2);
    rocha.setValor(16);
    rocha.setMaterial(8);

    try{
        dao.inserirrocha(rocha);
    }catch(SQLException e) {
        System.out.println(e);
    }
}

public void insVulcanite(){
    Rocha rocha = new Rocha();
    rocha.setNome_roc("Vulcanite");
    rocha.setTamanho(1);
    rocha.setDureza(4);
    rocha.setQuantidade(2);
    rocha.setValor(20);
    rocha.setMaterial(9);

    try{
        dao.inserirrocha(rocha);
    }catch(SQLException e) {
        System.out.println(e);
    }
}

public void insOrganilite(){
    Rocha rocha = new Rocha();
    rocha.setNome_roc("Organilite");
    rocha.setTamanho(1);
    rocha.setDureza(4);
    rocha.setQuantidade(2);
    rocha.setValor(22);
    rocha.setMaterial(10);

    try{
        dao.inserirrocha(rocha);
    }catch(SQLException e) {
        System.out.println(e);
    }
}

public void insFoxurus(){
    Rocha rocha = new Rocha();
    rocha.setNome_roc("Foxurus");
    rocha.setTamanho(1);
    rocha.setDureza(5);
    rocha.setQuantidade(2);
    rocha.setValor(24);
    rocha.setMaterial(11);

    try{
        dao.inserirrocha(rocha);
    }catch(SQLException e) {
        System.out.println(e);
    }
}

public void insRaionita(){
    Rocha rocha = new Rocha();
    rocha.setNome_roc("Raionita");
    rocha.setTamanho(1);
    rocha.setDureza(6);
    rocha.setQuantidade(2);
    rocha.setValor(30);
    rocha.setMaterial(12);

    try{
        dao.inserirrocha(rocha);
    }catch(SQLException e) {
        System.out.println(e);
    }
}

public void insDiamante(){
    Rocha rocha = new Rocha();
    rocha.setNome_roc("Diamante");
    rocha.setTamanho(1);
    rocha.setDureza(7);
    rocha.setQuantidade(2);
    rocha.setValor(40);
    rocha.setMaterial(13);

    try{
        dao.inserirrocha(rocha);
    }catch(SQLException e) {
        System.out.println(e);
    }
}

public void insAurius(){
    Rocha rocha = new Rocha();
    rocha.setNome_roc("Aurius");
    rocha.setTamanho(1);
    rocha.setDureza(8);
    rocha.setQuantidade(2);
    rocha.setValor(50);
    rocha.setMaterial(14);

    try{
        dao.inserirrocha(rocha);
    }catch(SQLException e) {
        System.out.println(e);
    }
}

public void insLavita(){
    Rocha rocha = new Rocha();
    rocha.setNome_roc("Lavita");
    rocha.setTamanho(1);
    rocha.setDureza(8);
    rocha.setQuantidade(2);
    rocha.setValor(60);
    rocha.setMaterial(15);

    try{
        dao.inserirrocha(rocha);
    }catch(SQLException e) {
        System.out.println(e);
    }
}

public void insMagnetar(){
    Rocha rocha = new Rocha();
    rocha.setNome_roc("Magnetar");
    rocha.setTamanho(1);
    rocha.setDureza(9);
    rocha.setQuantidade(2);
    rocha.setValor(200);
    rocha.setMaterial(16);

    try{
        dao.inserirrocha(rocha);
    }catch(SQLException e) {
        System.out.println(e);
    }
}

public void insDivinus(){
    Rocha rocha = new Rocha();
    rocha.setNome_roc("Divinus");
    rocha.setTamanho(1);
    rocha.setDureza(10);
    rocha.setQuantidade(1);
    rocha.setValor(500);
    rocha.setMaterial(17);

    try{
        dao.inserirrocha(rocha);
    }catch(SQLException e) {
        System.out.println(e);
    }
}

//***********o resto**************************************


  public void editarrocha (int material, String nome_roc){
        Rocha rocha = new Rocha (nome_roc, material );
        try{
        dao.editarrocha(rocha);
        }catch(SQLException e) {
            System.out.println(e);
        } 
       
    }
  public void deletarrocha (int material){
  
        try{
        dao.deletarrocha(material);
        }catch(SQLException e) {
            System.out.println(e);
        } 
       
    }
       
    
    public void Listagem(){
        
        
       try{  
    List<Rocha> lista = dao.Listagem();
       for(Rocha a : lista){
           System.out.println(a);
       }
      
       }catch(SQLException e) {
           
            System.out.println(e);
        } 
}
    public Rocha buscarPorId(int material){
    try{
        return dao.buscarPorId(material);
    }catch(SQLException e) {
        System.out.println(e);
        return null;
    }
}
}
