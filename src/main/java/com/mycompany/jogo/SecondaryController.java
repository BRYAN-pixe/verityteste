package com.mycompany.jogo;

import static com.mycompany.jogo.App.personagem;
import com.mycompany.jogo.classes.Forgeiro;
import com.mycompany.jogo.controllers.EquipamentoController;
import com.mycompany.jogo.controllers.ForgeiroController;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.TextField;

public class SecondaryController {
    
    ForgeiroController forgeiroc = new ForgeiroController();
    EquipamentoController equips = new EquipamentoController();
    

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
aviso.setTitle("Personagem criado");
aviso.setHeaderText(null); 
aviso.setContentText(classe.getValue() + " " + nome.getText() + " criado com sucesso!");
aviso.showAndWait();

if (classe.getValue()=="Lenhador")
{
    forgeiroc.inserirforgeiro(nome.getText(), 1, classe.getValue(), 1, 6, 5, 4, 40, gens.getValue());
    

}
else if (classe.getValue()=="Minerador")
{
    forgeiroc.inserirforgeiro(nome.getText(), 3, classe.getValue(), 1, 5, 3, 4, 60, gens.getValue());
   
}
else if (classe.getValue()=="Forgeiro")
{
    forgeiroc.inserirforgeiro(nome.getText(), 3, classe.getValue(), 1, 3, 5, 6, 40, gens.getValue());
}

       }
       else if (gens.getValue()=="Feminino")
       {
           if (classe.getValue()=="Lenhador")
           {
aviso.setTitle("Personagem criada");
aviso.setHeaderText(null); 
aviso.setContentText("Lenhadora " + nome.getText() + " Criada com sucesso!");
aviso.showAndWait();

forgeiroc.inserirforgeiro(nome.getText(), 1, classe.getValue(), 1, 6, 5, 4, 40, gens.getValue());
           }
           else if (classe.getValue()=="Forgeiro")
           {
aviso.setTitle("Personagem criada");
aviso.setHeaderText(null); 
aviso.setContentText("Forgeira " + nome.getText() + " criada com sucesso!");
aviso.showAndWait();

forgeiroc.inserirforgeiro(nome.getText(), 3, classe.getValue(), 1, 3, 5, 6, 40, gens.getValue());
           }
           else if (classe.getValue()=="Minerador")
           {
aviso.setTitle("Personagem criada");
aviso.setHeaderText(null); 
aviso.setContentText("Mineradora " + nome.getText() + " criada com sucesso!");
aviso.showAndWait();

forgeiroc.inserirforgeiro(nome.getText(), 3, classe.getValue(), 1, 5, 3, 4, 60, gens.getValue());
           }
 
       }
      
       App.setRoot("inicio");
      
       }

    @FXML
    private void comecar() throws IOException {
        List<Forgeiro> personagens = forgeiroc.listar();

        if (personagens.isEmpty()) {
            Alert aviso = new Alert(AlertType.INFORMATION);
            aviso.setTitle("Começar jogo");
            aviso.setHeaderText(null);
            aviso.setContentText("Nenhum personagem encontrado. Crie um personagem primeiro.");
            aviso.showAndWait();
            return;
        }

        List<String> opcoes = new ArrayList<>();
        for (Forgeiro f : personagens) {
            opcoes.add(f.getNome() + " (" + f.getClasse() + ") #" + f.getId());
        }

        ChoiceDialog<String> escolha = new ChoiceDialog<>(opcoes.get(0), opcoes);
        escolha.setTitle("Começar jogo");
        escolha.setHeaderText(null);
        escolha.setContentText("Escolha seu personagem:");

        Optional<String> resultado = escolha.showAndWait();
        if (resultado.isPresent()) {
            App.personagem = personagens.get(opcoes.indexOf(resultado.get()));
            App.dia = forgeiroc.buscarDia(App.personagem.getId());
            App.setRoot("historia");   // história e regras; o botão avançar leva à vila
            
            equips.inserirequipamento("picareta_madeira", -1, "picareta", 1000, 0, personagens.get(opcoes.indexOf(resultado.get())).getId());
            equips.inserirequipamento("machado_madeira", -1, "machado", 1000, 0, personagens.get(opcoes.indexOf(resultado.get())).getId());
            equips.inserirequipamento("pa_madeira", -1, "pa", 1000, 0, personagens.get(opcoes.indexOf(resultado.get())).getId());
        }
    }
    
    
    @FXML
    private void deletar() throws IOException {
     List<Forgeiro> personagens = forgeiroc.listar();

        if (personagens.isEmpty()) {
            Alert aviso = new Alert(AlertType.INFORMATION);
            aviso.setTitle("Deletar personagem");
            aviso.setHeaderText(null);
            aviso.setContentText("Nenhum personagem encontrado.");
            aviso.showAndWait();
            return;
        }

        List<String> opcoes = new ArrayList<>();
        for (Forgeiro f : personagens) {
            opcoes.add(f.getNome() + " (" + f.getClasse() + ") #" + f.getId());
         
        }

        ChoiceDialog<String> escolha = new ChoiceDialog<>(opcoes.get(0), opcoes);
        escolha.setTitle("Deletar jogo");
        escolha.setHeaderText(null);
        escolha.setContentText("Remova seu personagem:");

        Optional<String> resultado = escolha.showAndWait();
        if (resultado.isPresent()) {
           forgeiroc.deletarforgeiro(personagens.get(opcoes.indexOf(resultado.get())).getId());
            
        }
    }
}
