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
    private int sele = 1;
    RochaController controller1 = new RochaController();
    
    @FXML private void avansar(){
        
    
       Rocha rocha = controller1.buscarPorId(sele + 1);

    if (rocha == null) {          
        sele = 1;
        rocha = controller1.buscarPorId(1);
    }
    if (rocha == null) {          
        return;
    }

    sele++;
    nome.setText(rocha.getNome_roc());
    val.setText(String.format(Locale.forLanguageTag("pt-BR"), "Valor de venda: R$ %.2f por kg", rocha.getValor()));
    dur.setText("Dureza: " + (int) rocha.getDureza());
    des.setText(descricaoPorId(sele));
    if(sele == 2){
    imagem.setImage(new Image(
            getClass().getResource("ferro.png").toExternalForm()));
    }else if(sele == 3){
        imagem.setImage(new Image(
            getClass().getResource("prata.png").toExternalForm()));
    }  else if(sele == 4){
        imagem.setImage(new Image(
            getClass().getResource("ouro.png").toExternalForm()));
    }  else if(sele == 5){
        imagem.setImage(new Image(
            getClass().getResource("platina.png").toExternalForm()));
    }  else if(sele == 6){
        imagem.setImage(new Image(
            getClass().getResource("rubi.png").toExternalForm()));
    }  else if(sele == 7){
        imagem.setImage(new Image(
            getClass().getResource("geloide.png").toExternalForm()));
    }   else if(sele == 8){
        imagem.setImage(new Image(
            getClass().getResource("esmeralda.png").toExternalForm()));
    } else if(sele == 9){
        imagem.setImage(new Image(
            getClass().getResource("vulcanite.png").toExternalForm()));
    }  else if(sele == 10){
        imagem.setImage(new Image(
            getClass().getResource("organilite.png").toExternalForm()));
    }  else if(sele == 11){
        imagem.setImage(new Image(
            getClass().getResource("foxurus.png").toExternalForm()));
    }  else if(sele == 12){
        imagem.setImage(new Image(
            getClass().getResource("raionita.png").toExternalForm()));
    }  else if(sele == 13){
        imagem.setImage(new Image(
            getClass().getResource("diamante.png").toExternalForm()));
    }  else if(sele == 14){
        imagem.setImage(new Image(
            getClass().getResource("aurios.png").toExternalForm()));
    }  else if(sele == 15){
        imagem.setImage(new Image(
            getClass().getResource("lavita.png").toExternalForm()));
    }  else if(sele == 16){
        imagem.setImage(new Image(
            getClass().getResource("magnetar.png").toExternalForm()));
    }  else if(sele == 17){
        imagem.setImage(new Image(
            getClass().getResource("divinus.png").toExternalForm()));
    }  else{
        imagem.setImage(new Image(
            getClass().getResource("pedra.png").toExternalForm()));
    }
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

    sele--;
    nome.setText(rocha.getNome_roc());
    val.setText(String.format(Locale.forLanguageTag("pt-BR"), "Valor de venda: R$ %.2f por kg", rocha.getValor()));
    dur.setText("Dureza: " + (int) rocha.getDureza());
    des.setText(descricaoPorId(sele));
    if(sele == 2){
    imagem.setImage(new Image(
            getClass().getResource("ferro.png").toExternalForm()));
    }else if(sele == 3){
        imagem.setImage(new Image(
            getClass().getResource("prata.png").toExternalForm()));
    }  else if(sele == 4){
        imagem.setImage(new Image(
            getClass().getResource("ouro.png").toExternalForm()));
    }  else if(sele == 5){
        imagem.setImage(new Image(
            getClass().getResource("platina.png").toExternalForm()));
    }  else if(sele == 6){
        imagem.setImage(new Image(
            getClass().getResource("rubi.png").toExternalForm()));
    }  else if(sele == 7){
        imagem.setImage(new Image(
            getClass().getResource("geloide.png").toExternalForm()));
    }   else if(sele == 8){
        imagem.setImage(new Image(
            getClass().getResource("esmeralda.png").toExternalForm()));
    } else if(sele == 9){
        imagem.setImage(new Image(
            getClass().getResource("vulcanite.png").toExternalForm()));
    }  else if(sele == 10){
        imagem.setImage(new Image(
            getClass().getResource("organilite.png").toExternalForm()));
    }  else if(sele == 11){
        imagem.setImage(new Image(
            getClass().getResource("foxurus.png").toExternalForm()));
    }  else if(sele == 12){
        imagem.setImage(new Image(
            getClass().getResource("raionita.png").toExternalForm()));
    }  else if(sele == 13){
        imagem.setImage(new Image(
            getClass().getResource("diamante.png").toExternalForm()));
    }  else if(sele == 14){
        imagem.setImage(new Image(
            getClass().getResource("aurios.png").toExternalForm()));
    }  else if(sele == 15){
        imagem.setImage(new Image(
            getClass().getResource("lavita.png").toExternalForm()));
    }  else if(sele == 16){
        imagem.setImage(new Image(
            getClass().getResource("magnetar.png").toExternalForm()));
    }  else if(sele == 17){
        imagem.setImage(new Image(
            getClass().getResource("divinus.png").toExternalForm()));
    }  else{
        imagem.setImage(new Image(
            getClass().getResource("pedra.png").toExternalForm()));
    }
        
    }
    
    

 @FXML private String descricaoPorId(int id) {
    switch (id) {
        case 1:  return "Rocha comum, encontrada em qualquer parede da caverna. Macia e fácil de quebrar.";
        case 2:  return "Metal resistente e abundante, base de ferramentas e armaduras simples.";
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
}
