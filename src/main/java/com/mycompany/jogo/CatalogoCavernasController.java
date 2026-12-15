package com.mycompany.jogo;

import com.mycompany.jogo.classes.Caverna;
import java.io.IOException;
import java.net.URL;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;

public class CatalogoCavernasController {
    @FXML private FlowPane caixaCatalogo;

    @FXML
    public void initialize() {
        caixaCatalogo.getChildren().clear();
        for (Caverna caverna : Cavernas.todas()) {
            caixaCatalogo.getChildren().add(criarCartao(caverna));
        }
    }

    private VBox criarCartao(Caverna caverna) {
        VBox cartao = new VBox(8);
        cartao.setAlignment(Pos.TOP_CENTER);
        cartao.setPrefWidth(255);
        cartao.setMinHeight(320);
        cartao.setStyle("-fx-background-color: #24343E; -fx-background-radius: 9; -fx-padding: 12;"
                + "-fx-border-color: #526773; -fx-border-radius: 9;");

        ImageView imagem = new ImageView(carregarImagem(caverna.getImagem()));
        imagem.setFitWidth(225);
        imagem.setFitHeight(115);
        imagem.setPreserveRatio(true);
        imagem.setSmooth(true);

        Label nome = new Label(caverna.getNome());
        nome.setWrapText(true);
        nome.setStyle("-fx-font-size: 17px; -fx-font-weight: bold; -fx-text-fill: #F2D7A0;");

        Label chance = new Label("Chance no primeiro sorteio: " + caverna.getChanceFormatada());
        chance.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #9DD6C4;");

        Label descricao = new Label(caverna.getDescricao());
        descricao.setWrapText(true);
        descricao.setMaxWidth(225);
        descricao.setStyle("-fx-font-size: 13px; -fx-text-fill: #E2E8EB;");

        Label minerios = new Label("Minérios: " + String.join(", ", caverna.getMinerios()));
        minerios.setWrapText(true);
        minerios.setMaxWidth(225);
        minerios.setStyle("-fx-font-size: 13px; -fx-text-fill: #C6D3D9;");

        cartao.getChildren().addAll(imagem, nome, chance, descricao, minerios);
        return cartao;
    }

    private Image carregarImagem(String arquivo) {
        URL url = getClass().getResource("imagens/" + arquivo);
        return url == null ? null : new Image(url.toExternalForm());
    }

    @FXML
    private void voltar() throws IOException {
        // do menu inicial volta ao menu; de dentro da partida volta às cavernas
        App.setRoot(App.personagem == null ? "inicio" : App.origemCatalogoCavernas);
    }
}
