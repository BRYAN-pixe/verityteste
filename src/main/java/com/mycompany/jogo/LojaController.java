package com.mycompany.jogo;

import com.mycompany.jogo.classes.Equipamento;
import com.mycompany.jogo.classes.OfertaLoja;
import com.mycompany.jogo.controllers.BatalhaController;
import com.mycompany.jogo.controllers.ForgeiroController;
import java.io.IOException;
import java.util.Locale;
import java.util.Random;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

/**
 * Loja: 5 madeiras, um equipamento aleatório e um encantamento aleatório (que ainda não faz nada).
 */
public class LojaController {

    ForgeiroController forgeiroc = new ForgeiroController();
    BatalhaController batalha = new BatalhaController();
    Random random = new Random();

    @FXML private Label lblDinheiro;
    @FXML private Button btnMadeira;
    @FXML private Button btnEquipamento;
    @FXML private Button btnEncantamento;

    @FXML public void initialize() {
        if (App.personagem != null) {
            int id = App.personagem.getId();
            if (App.ofertaLoja == null || !App.ofertaLoja.valeAgora(App.visitasCaverna, id)) {
                App.ofertaLoja = OfertaLoja.sortear(batalha.listarRochas(), id, App.visitasCaverna, random);
            }
        }
        atualizarTela();
    }

    @FXML private void comprarMadeira() {
        if (App.personagem == null) {
            aviso("Nenhum personagem foi escolhido.");
            return;
        }
        if (forgeiroc.comprarMadeira(App.personagem.getId())) {
            aviso("Você comprou " + ForgeiroController.MADEIRA_COMPRADA + " madeiras por "
                    + preco(ForgeiroController.PRECO_MADEIRA5) + ".");
        } else {
            aviso("Não foi possível comprar: dinheiro insuficiente.");
        }
        atualizarTela();
    }

    @FXML private void comprarEquipamento() {
        OfertaLoja oferta = App.ofertaLoja;
        if (App.personagem == null) {
            aviso("Nenhum personagem foi escolhido.");
            return;
        }
        if (oferta == null || oferta.isVendida()) {
            return;
        }
        if (forgeiroc.comprarEquipamento(App.personagem.getId(), oferta)) {
            oferta.vender();
            aviso("Você comprou " + oferta.getEquipamento().getNome_equi() + " por " + preco(oferta.getPreco()) + ".");
        } else {
            aviso("Não foi possível comprar: dinheiro insuficiente.");
        }
        atualizarTela();
    }

    @FXML private void voltar() throws IOException {
        App.setRoot("vila");
    }

    private void atualizarTela() {
        if (App.personagem == null) {
            lblDinheiro.setText("Nenhum personagem escolhido");
        } else {
            int dinheiro = forgeiroc.listarInventario(App.personagem.getId()).getOrDefault("dinheiro", 0);
            lblDinheiro.setText("Seu dinheiro: " + preco(dinheiro));
        }

        btnMadeira.setText(ForgeiroController.MADEIRA_COMPRADA + " MADEIRAS - " + preco(ForgeiroController.PRECO_MADEIRA5));
        btnEncantamento.setText("ENCANTAMENTO ALEATÓRIO - " + preco(ForgeiroController.PRECO_ENCANTAMENTO));

        OfertaLoja oferta = App.ofertaLoja;
        if (oferta == null) {
            btnEquipamento.setText("SEM EQUIPAMENTO DISPONÍVEL");
            btnEquipamento.setDisable(true);
        } else if (oferta.isVendida()) {
            btnEquipamento.setText("EQUIPAMENTO VENDIDO - volte depois de sair da caverna");
            btnEquipamento.setDisable(true);
        } else {
            Equipamento e = oferta.getEquipamento();
            btnEquipamento.setText(e.getNome_equi() + " | nível " + e.getNivel_equi()
                    + " | durabilidade " + (int) e.getDurabilidade() + " - " + preco(oferta.getPreco()));
            btnEquipamento.setDisable(false);
        }
    }

    private String preco(double valor) {
        return String.format(Locale.forLanguageTag("pt-BR"), "R$ %.2f", valor);
    }

    private void aviso(String texto) {
        Alert aviso = new Alert(AlertType.INFORMATION);
        aviso.setTitle("Loja");
        aviso.setHeaderText(null);
        aviso.setContentText(texto);
        aviso.showAndWait();
    }
}

