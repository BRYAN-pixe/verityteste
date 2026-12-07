/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.jogo;

import com.mycompany.jogo.classes.Rocha;
import com.mycompany.jogo.controllers.RochaController;
import java.io.IOException;
import java.util.Locale;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/**
 *
 * @author SAMSUNG
 */
public class CataController {
    @FXML private Label nome;
    @FXML private Label val;
    @FXML private Label dur;
    @FXML private Label des;
    @FXML private ImageView imagem;
    @FXML private Label nome_e;
    @FXML private Label val_e;
    @FXML private Label cap;
    @FXML private Label des_e;
    @FXML private ImageView imagem_e;
    private int sele = 1;
    private int ord = 0;
    RochaController controller1 = new RochaController();
    
    @FXML private void sair() throws IOException{
    App.setRoot("inicio");
    }
       @FXML private void teste() throws IOException{
    App.setRoot("mines");
    }
    
    @FXML private void avansar(){
        
    
       Rocha rocha = controller1.buscarPorId(sele + 1);

    if (rocha == null) {          
        sele = 0;
        rocha = controller1.buscarPorId(1);
    }
    if (rocha == null) {          
        return;
    }

    sele++;
    nome.setText(rocha.getNome_roc());
    val.setText(String.format(Locale.forLanguageTag("pt-BR"), "R$ %.2f por kg", rocha.getValor()));
    dur.setText("Dureza: " + (int) rocha.getDureza());
    des.setText(descricaoPorId(sele));
    imagem.setImage(new Image(
            getClass().getResource("imagens/"+rocha.getNome_roc()+".png").toExternalForm()));
}
    
    @FXML private void voltar(){
            
    
       Rocha rocha = controller1.buscarPorId(sele - 1);

    if (rocha == null) {          
        sele = 1;
        rocha = controller1.buscarPorId(1);
    }
    if (rocha == null) {          
        return;
    }
if(sele == 1){
    
    sele = 17;
    nome.setText(controller1.buscarPorId(sele).getNome_roc());
    val.setText(String.format(Locale.forLanguageTag("pt-BR"), "R$ %.2f por kg", controller1.buscarPorId(sele).getValor()));
    dur.setText("Dureza: " + (int)  controller1.buscarPorId(sele).getDureza());
    des.setText(descricaoPorId(sele));
    imagem.setImage(new Image(
            getClass().getResource("imagens/"+controller1.buscarPorId(sele).getNome_roc()+".png").toExternalForm()));
        
}else{sele--;
    
    
    nome.setText(rocha.getNome_roc());
    val.setText(String.format(Locale.forLanguageTag("pt-BR"), "R$ %.2f por kg", rocha.getValor()));
    dur.setText("Dureza: " + (int) rocha.getDureza());
    des.setText(descricaoPorId(sele));
    imagem.setImage(new Image(
            getClass().getResource("imagens/"+rocha.getNome_roc()+".png").toExternalForm()));
        }
    }
    
    

 @FXML private String descricaoPorId(int id) {
    switch (id) {
        case 1:  return "Água mole pedra dura, tanto bate até que fura.";
        case 2:  return "Metal inicial de todo forgeiro, comum e eficaz, perfeito para qualquer aventura";
        case 3:  return "Metal brilhante e valioso, bom condutor, muito usado em joias.";
        case 4:  return "Metal precioso e macio, de brilho dourado, muito cobiçado pelos comerciantes.";
        case 5:  return "Metal raro e pesado que quase não enferruja. Vale mais que o ouro.";
        case 6:  return "Gema vermelha e dura, encontrada em veios profundos da caverna.";
        case 7:  return "Cristal azul-claro que parece gelo e continua frio ao toque.";
        case 8:  return "Gema de verde intenso, valorizada pela cor e pela raridade.";
        case 9:  return "Rocha escura formada perto de lava, guarda calor mesmo depois de extraída.";
        case 10: return "Mineral estranho, com veios que lembram fibras vivas. Cresce nas paredes úmidas.";
        case 11: return "Mineral alaranjado de brilho tremeluzente, muito procurado pelos forgeiros.";
        case 12: return "Mineral que solta faíscas quando é golpeado. Muito duro.";
        case 13: return "A gema mais dura de todas, transparente. Só se extrai com broca.";
        case 14: return "Metal raro de brilho dourado-avermelhado, que reluz até no escuro.";
        case 15: return "Minério incandescente que lembra lava solidificada. Perigoso de manusear.";
        case 16: return "Minério de campo magnético tão forte que puxa as ferramentas de metal.";
        case 17: return "O minério mais raro e duro que existe. Poucos mineradores chegam a ver um.";
        default: return "Sem descrição.";
    }
}
 @FXML private void avansar2(){
     ord++;
     if(ord == 0){
 nome_e.setText("picareta");
 des_e.setText("a picareta é o item ultilizado para minerar os minerios");
 cap.setText("pode minerar rochas com dureza até a sua capacidade + 1");
 val_e.setText("seu valor de compra é igual a seu material * 2,5");
 imagem_e.setImage(new Image(
            getClass().getResource("imagens/picareta.png").toExternalForm()));
 }else if(ord == 1){
  nome_e.setText("machado");
 des_e.setText("o machado é o item ultilizado para coletar madeiras");
 cap.setText("corta mais rapido quanto melhor o seu material");
 val_e.setText("seu valor de compra é igual a seu material * 2,5");
 imagem_e.setImage(new Image(
            getClass().getResource("imagens/Machado.png").toExternalForm()));
 }else if(ord == 2){
  nome_e.setText("pá");
 des_e.setText("a pá é o item para as escavações");
 cap.setText("cava mais rapido quanto melhor o seu material");
 val_e.setText("seu valor de compra é igual a seu material * 1,5");
 imagem_e.setImage(new Image(
            getClass().getResource("imagens/Pa.png").toExternalForm()));
 }else{
 ord = 0;
  nome_e.setText("picareta");
 des_e.setText("a picareta é o item ultilizado para minerar os minerios");
 cap.setText("pode minerar rochas com dureza até a sua capacidade + 1");
 val_e.setText("seu valor de compra é igual a seu material * 2,5");
 imagem_e.setImage(new Image(
            getClass().getResource("imagens/Picareta.png").toExternalForm()));
 }
 }
 
 @FXML private void voltar2(){
     ord--;
     if(ord == 0){
 nome_e.setText("picareta");
 des_e.setText("a picareta é o item ultilizado para minerar os minerios");
 cap.setText("pode minerar rochas com dureza até a sua capacidade + 1");
 val_e.setText("seu valor de compra é igual a seu material * 2,5");
 imagem_e.setImage(new Image(
            getClass().getResource("imagens/Picareta.png").toExternalForm()));
 }else if(ord == 1){
  nome_e.setText("machado");
 des_e.setText("o machado é o item ultilizado para coletar madeiras");
 cap.setText("corta mais rapido quanto melhor o seu material");
 val_e.setText("seu valor de compra é igual a seu material * 2,5");
 imagem_e.setImage(new Image(
            getClass().getResource("imagens/Machado.png").toExternalForm()));
 }else if(ord == 2){
  nome_e.setText("pá");
 des_e.setText("a pá é o item para as escavações");
 cap.setText("cava mais rapido quanto melhor o seu material");
 val_e.setText("seu valor de compra é igual a seu material * 1,5");
 imagem_e.setImage(new Image(
            getClass().getResource("imagens/Pa.png").toExternalForm()));
 }else{
 ord = 2;
  nome_e.setText("pá");
 des_e.setText("a pá é o item para as escavações");
 cap.setText("cava mais rapido quanto melhor o seu material");
 val_e.setText("seu valor de compra é igual a seu material * 1,5");
 imagem_e.setImage(new Image(
            getClass().getResource("imagens/Pa.png").toExternalForm()));
 }
 }
 
}
