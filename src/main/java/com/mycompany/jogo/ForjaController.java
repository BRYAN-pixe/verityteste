package com.mycompany.jogo;

import com.mycompany.jogo.classes.Equipamento;
import com.mycompany.jogo.classes.Rocha;
import com.mycompany.jogo.controllers.BatalhaController;
import com.mycompany.jogo.controllers.ForgeiroController;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ChoiceDialog;

/**
 * Forja: troca rochas e madeira por um equipamento novo.
 */
public class ForjaController {

    ForgeiroController forgeiroc = new ForgeiroController();
    BatalhaController batalha = new BatalhaController();

    @FXML private void picareta() { forjar("picareta"); }
    @FXML private void machado() { forjar("machado"); }
    @FXML private void pa(){ forjar("pa");}

    @FXML private void voltar() throws IOException {
        App.setRoot("vila");
    }

    private void forjar(String tipo) {
        if (App.personagem == null) {
            aviso("Nenhum personagem foi escolhido.");
            return;
        }
        int idPersonagem = App.personagem.getId();
        Map<String, Integer> inventario = forgeiroc.listarInventario(idPersonagem);

        int madeira = inventario.getOrDefault("madeira", 0);
        if (madeira < ForgeiroController.MADEIRA_PARA_FORJAR) {
            aviso("Você precisa de " + ForgeiroController.MADEIRA_PARA_FORJAR
                    + " madeiras para forjar. Você tem " + madeira + ".");
            return;
        }

        List<Rocha> rochas = new ArrayList<>();
        List<String> opcoes = new ArrayList<>();
        for (Rocha r : batalha.listarRochas()) {
            int quantidade = inventario.getOrDefault(r.getColuna(), 0);
            if (quantidade >= ForgeiroController.ROCHAS_PARA_FORJAR) {
                rochas.add(r);
                opcoes.add(r.getNome_roc() + " (" + quantidade + ")");
            }
        }
        if (opcoes.isEmpty()) {
            aviso("Você não tem nenhuma rocha com " + ForgeiroController.ROCHAS_PARA_FORJAR + " ou mais unidades.");
            return;
        }

        ChoiceDialog<String> escolha = new ChoiceDialog<>(opcoes.get(0), opcoes);
        escolha.setTitle("Forja");
        escolha.setHeaderText(null);
        escolha.setContentText("Escolha a rocha para forjar (" + tipo + "): gasta "
                + ForgeiroController.ROCHAS_PARA_FORJAR + " da rocha e "
                + ForgeiroController.MADEIRA_PARA_FORJAR + " madeiras.");
        Optional<String> escolhida = escolha.showAndWait();
        if (!escolhida.isPresent()) {
            return;
        }

        Rocha rocha = rochas.get(opcoes.indexOf(escolhida.get()));
        Equipamento novo = rocha.criarEquipamento(tipo, idPersonagem);
        if (forgeiroc.forjar(idPersonagem, rocha, tipo)) {
            aviso("Você forjou " + novo.getNome_equi() + " (nível " + novo.getNivel_equi()
                    + ", durabilidade " + (int) novo.getDurabilidade() + ").");
        } else {
            aviso("Não foi possível forjar: materiais insuficientes.");
        }
    }

    private void aviso(String texto) {
        Alert aviso = new Alert(AlertType.INFORMATION);
        aviso.setTitle("Forja");
        aviso.setHeaderText(null);
        aviso.setContentText(texto);
        aviso.showAndWait();
    }
}
