package com.mycompany.jogo;

import com.mycompany.jogo.controllers.ForgeiroController;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;

public class SecondaryController {
    
    ForgeiroController forgeiroc = new ForgeiroController();

    @FXML
    private void switchToPrimary() throws IOException {
        App.setRoot("primary");
    }
    @FXML
   private TextField nome;
    @FXML
   private ChoiceBox<String> classe;
     @FXML
   private ChoiceBox<String> gens;
   
   @FXML private void initialize(){
       classe.getItems().addAll(
       "Lenhador", "Forgeiro", "Minerador"
       
       );
       gens.getItems().addAll(
       "Masculino", "Feminino", "Outro"
       );
   }
   @FXML
    private void salvar() throws IOException  {
       Alert aviso = new Alert(AlertType.INFORMATION);
       if (gens.getValue()=="Masculino" || gens.getValue()=="Outro")
       {
aviso.setTitle("Personagem criada");
aviso.setHeaderText(null); 
aviso.setContentText(classe.getValue() + " " + nome.getText() + " criado com sucesso!");
aviso.showAndWait();
       }
       else if (gens.getValue()=="Feminino")
       {
           if (classe.getValue()=="Lenhador")
           {
aviso.setTitle("Personagem criada");
aviso.setHeaderText(null); 
aviso.setContentText("Lenhadora " + nome.getText() + " Criada com sucesso!");
aviso.showAndWait();
           }
           else if (classe.getValue()=="Forgeiro")
           {
aviso.setTitle("Personagem criada");
aviso.setHeaderText(null); 
aviso.setContentText("Forgeira " + nome.getText() + " criada com sucesso!");
aviso.showAndWait();
           }
           else if (classe.getValue()=="Minerador")
           {
aviso.setTitle("Personagem criada");
aviso.setHeaderText(null); 
aviso.setContentText("Mineradora " + nome.getText() + " criada com sucesso!");
aviso.showAndWait();
           }
       }
       App.setRoot("inicio");
       forgeiroc.inserirforgeiro(nome.getText(), 1, classe.getValue(), 1, 1, 1, 1, 1, gens.getValue());
       }
    }
  
