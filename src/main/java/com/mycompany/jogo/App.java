package com.mycompany.jogo;

import com.mycompany.jogo.classes.Equipamento;
import com.mycompany.jogo.classes.Forgeiro;
import com.mycompany.jogo.classes.Caverna;
import com.mycompany.jogo.classes.OfertaLoja;
import java.util.ArrayList;
import java.util.List;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    public static String imagems;
    public static Equipamento equipamento;
    public static OfertaLoja ofertaLoja;
        public static int visitasCaverna;
    public static Forgeiro personagem;   // personagem escolhido em "Começar jogo"
    public static List<Caverna> cavernasDisponiveis = new ArrayList<>();
    public static Caverna cavernaSelecionada;

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("inicio"), 640, 480);
        stage.setScene(scene);
        stage.show();
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

}