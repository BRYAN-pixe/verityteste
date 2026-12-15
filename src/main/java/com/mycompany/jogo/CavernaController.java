package com.mycompany.jogo;

import com.mycompany.jogo.classes.Caverna;
import java.io.IOException;
import java.net.URL;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class CavernaController {
    @FXML private HBox caixaCavernas;
    @FXML private Label lblAviso;

    @FXML
    public void initialize() {
        caixaCavernas.getChildren().clear();
        if (App.cavernasDisponiveis == null || App.cavernasDisponiveis.size() != 3) {
            App.cavernasDisponiveis = Cavernas.sortearTres();
        }
        for (Caverna caverna : App.cavernasDisponiveis) {
            caixaCavernas.getChildren().add(criarCartao(caverna));
        }
    }

    private VBox criarCartao(Caverna caverna) {
        VBox cartao = new VBox(12);
        cartao.setAlignment(javafx.geometry.Pos.CENTER);
        cartao.getStyleClass().add("caverna-card");
        cartao.setPrefWidth(180);
        cartao.setPrefHeight(280);

        ImageView imagem = new ImageView(carregarImagem(caverna.getImagem()));
        imagem.setFitWidth(150);
        imagem.setFitHeight(95);
        imagem.setPreserveRatio(true);
        imagem.setSmooth(true);

        Label nome = new Label(caverna.getNome());
        nome.getStyleClass().add("caverna-nome");
        Label chance = new Label("Chance de sorteio: " + caverna.getChanceFormatada());
        chance.getStyleClass().add("caverna-chance");
        Label minerios = new Label("Minérios: " + String.join(", ", caverna.getMinerios()));
        minerios.getStyleClass().add("caverna-minerios");
        minerios.setWrapText(true);
        minerios.setMaxWidth(155);

        Button escolher = new Button("ENTRAR");
        escolher.getStyleClass().add("cat-button");
        escolher.setPrefWidth(150);
        escolher.setOnAction(event -> entrar(caverna));

        cartao.getChildren().addAll(imagem, nome, chance, minerios, escolher);
        return cartao;
    }

    private Image carregarImagem(String arquivo) {
        URL url = getClass().getResource("imagens/" + arquivo);
        return url == null ? null : new Image(url.toExternalForm());
    }

    private void entrar(Caverna caverna) {
        if (App.personagem == null) {
            lblAviso.setText("Escolha um personagem em NOVO JOGO antes de entrar numa caverna.");
            return;
        }
        try {
            VilaController vila = new VilaController();
            if (!vila.escolherEquipamento("picareta", "Qual picareta você quer usar?")) return;
            App.cavernaSelecionada = caverna;
            App.setRoot("mines");
        } catch (IOException ex) {
            lblAviso.setText("Não foi possível abrir a caverna: " + ex.getMessage());
        }
    }

    @FXML
    private void abrirCatalogo() throws IOException {
        App.origemCatalogoCavernas = "cavernas";
        App.setRoot("catalogo-cavernas");
    }

    @FXML
    private void voltar() throws IOException {
        if (App.personagem == null) {      // sem partida: volta ao menu
            App.setRoot("inicio");
            return;
        }
        App.sairDaCaverna();   // passa o dia, cobra o aluguel e abre a vila (ou a tela "pego")
    }
}
