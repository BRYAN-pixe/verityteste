package com.mycompany.jogo;

import com.mycompany.jogo.classes.Equipamento;
import com.mycompany.jogo.classes.Rocha;
import com.mycompany.jogo.controllers.BatalhaController;
import com.mycompany.jogo.controllers.EquipamentoController;
import com.mycompany.jogo.controllers.ForgeiroController;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.layout.HBox;


public class VilaController {

    ForgeiroController forgeiroc = new ForgeiroController();
    BatalhaController batalha = new BatalhaController();
    EquipamentoController equipamentoc = new EquipamentoController();

      Random random = new Random();

        int numero = random.nextInt(100) + 1;

    @FXML private HBox menuLoja;

    @FXML
    private void caverna() throws IOException {
        App.cavernaSelecionada = null;
        App.cavernasDisponiveis = Cavernas.sortearTres();
        App.setRoot("cavernas");
    }
  
    public boolean escolherEquipamento(String tipo, String pergunta) {
        App.equipamento = null;
        if (App.personagem == null) {
            return true;
        }

        List<Equipamento> disponiveis = new ArrayList<>();
        List<String> opcoes = new ArrayList<>();
        for (Equipamento e : equipamentoc.listarPorDono(App.personagem.getId())) {
            if (e.getTipo() != null && e.getTipo().equalsIgnoreCase(tipo)) {
                disponiveis.add(e);
                opcoes.add(e.getNome_equi() + " #" + e.getId_equi()
                        + " (capacidade " + e.getNivel_equi() + ", durabilidade " + (int) e.getDurabilidade() + ")");
            }
        }
        if (opcoes.isEmpty()) {
            return true;
        }

        ChoiceDialog<String> escolha = new ChoiceDialog<>(opcoes.get(0), opcoes);
        escolha.setTitle("Equipamento");
        escolha.setHeaderText(null);
        escolha.setContentText(pergunta);
        Optional<String> escolhido = escolha.showAndWait();
        if (!escolhido.isPresent()) {
            return false;
        }
        App.equipamento = disponiveis.get(opcoes.indexOf(escolhido.get()));
        return true;
    }

    @FXML
    private void loja() {
        menuLoja.setVisible(true);
        menuLoja.setManaged(true);
    }
    @FXML private void floresta() throws IOException{
        if (escolherEquipamento("machado", "Qual machado você quer usar?")) {
            App.setRoot("floresta");
        }
    }
    @FXML private void forja() throws IOException{
        App.setRoot("forja");
    }
    @FXML private void compra()throws IOException{
        App.setRoot("loja");
    }
    

    @FXML
    private void vender() {
        if (App.personagem == null) {
            aviso("Nenhum personagem foi escolhido.");
            return;
        }
        int idPersonagem = App.personagem.getId();

        Map<String, Integer> inventario = forgeiroc.listarInventario(idPersonagem);
        List<Rocha> rochas = new ArrayList<>();
        List<String> opcoes = new ArrayList<>();
        for (Rocha r : batalha.listarRochas()) {
            int quantidade = inventario.getOrDefault(r.getColuna(), 0);
            if (quantidade > 0) {
                rochas.add(r);
                opcoes.add(r.getNome_roc() + " (" + quantidade + ")");
            }
        }
        if (opcoes.isEmpty()) {
            aviso("Seu inventário está vazio.");
            return;
        }

        ChoiceDialog<String> escolhaRocha = new ChoiceDialog<>(opcoes.get(0), opcoes);
        escolhaRocha.setTitle("Vender");
        escolhaRocha.setHeaderText(null);
        escolhaRocha.setContentText("Escolha o minério:");
        Optional<String> escolhida = escolhaRocha.showAndWait();
        if (!escolhida.isPresent()) {
            return;
        }
        Rocha rocha = rochas.get(opcoes.indexOf(escolhida.get()));
        int disponivel = inventario.get(rocha.getColuna());

        List<Integer> quantidades = new ArrayList<>();
        for (int i = 1; i <= disponivel; i++) {
            quantidades.add(i);
        }
        ChoiceDialog<Integer> escolhaQuantidade = new ChoiceDialog<Integer>(1, quantidades);
        escolhaQuantidade.setTitle("Vender");
        escolhaQuantidade.setHeaderText(null);
        escolhaQuantidade.setContentText("Quantidade de " + rocha.getNome_roc() + " (você tem " + disponivel + "):");
        Optional<Integer> quantidade = escolhaQuantidade.showAndWait();
        if (!quantidade.isPresent()) {
            return;
        }

        if (forgeiroc.venderDoInventario(idPersonagem, rocha, quantidade.get())) {
            String ganho = String.format(Locale.forLanguageTag("pt-BR"), "R$ %.2f", rocha.valorDe(quantidade.get()));
            aviso("Você vendeu " + quantidade.get() + " de " + rocha.getNome_roc() + " e recebeu " + ganho + ".");
        } else {
            aviso("Não foi possível vender: quantidade insuficiente no inventário.");
        }
    }

    private void aviso(String texto) {
        Alert aviso = new Alert(AlertType.INFORMATION);
        aviso.setTitle("Loja");
        aviso.setHeaderText(null);
        aviso.setContentText(texto);
        aviso.showAndWait();
    }
}
