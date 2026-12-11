package com.mycompany.jogo;

import com.mycompany.jogo.classes.Caverna;
import java.io.IOException;
import java.net.URL;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class CatalogoController {
    @FXML private VBox listaCatalogo;

    @FXML
    public void initialize() {
        for (Caverna c : Cavernas.todas()) {
            HBox linha = new HBox(16);
            linha.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
            linha.setStyle("-fx-background-color: #24343e; -fx-background-radius: 9; -fx-padding: 12; -fx-border-color: #435762; -fx-border-radius: 9;");

            ImageView imagem = new ImageView();
            URL url = getClass().getResource("imagens/" + c.getImagem());
            if (url != null) imagem.setImage(new Image(url.toExternalForm()));
            imagem.setFitWidth(125);
            imagem.setFitHeight(90);
            imagem.setPreserveRatio(true);

            VBox textos = new VBox(5);
            Label nome = new Label(c.getNome());
            nome.setStyle("-fx-font-size: 19px; -fx-font-weight: bold; -fx-text-fill: #f0c879;");
            Label chance = new Label("Chance: " + c.getChanceFormatada());
            chance.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #9ed5bd;");
            Label descricao = new Label(c.getDescricao());
            descricao.setWrapText(true);
            descricao.setStyle("-fx-font-size: 13px; -fx-text-fill: #e0e7e9;");
            descricao.setMaxWidth(390);
            Label minerios = new Label("Minérios: " + String.join(", ", c.getMinerios()));
            minerios.setWrapText(true);
            minerios.setStyle("-fx-font-size: 13px; -fx-text-fill: #c2d0d5;");
            minerios.setMaxWidth(390);
            textos.getChildren().addAll(nome, chance, descricao, minerios);
            linha.getChildren().addAll(imagem, textos);
            listaCatalogo.getChildren().add(linha);
        }
    }

    @FXML private void voltar() throws IOException { App.setRoot("cavernas"); }
}
