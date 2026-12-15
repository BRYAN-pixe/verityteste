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
import com.mycompany.jogo.controllers.ForgeiroController;
import java.util.Locale;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

import java.io.IOException;
import static javafx.application.Application.launch;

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
    /** Andar atual da expedição (começa em 1). */
public static int andar = 1;
public static final int ANDAR_GENO = 11;

    public static final int MINERIOS_PARA_TROCAR = 2;

    public static int energiaCaverna = -1;

    public static int mineriosDesdeTroca = 0;
    
    public static int dia = 1;
    
    public static final int DIAS_ALUGUEL = 5;

    public static void encerrarExpedicao() {
    energiaCaverna = -1;
    mineriosDesdeTroca = 0;
    andar = 1;
}

/** Dados mostrados na tela "pego" (fim de jogo por aluguel atrasado). */
public static String pegoNome = "";
public static int pegoDia = 0;
public static int pegoValor = 0;

/** Tela para onde o catálogo de cavernas volta ("inicio" ou "cavernas"). */
public static String origemCatalogoCavernas = "cavernas";

public static void reiniciarJogo() {
    encerrarExpedicao();
    equipamento = null;
    cavernaSelecionada = null;
    visitasCaverna = 0;
    dia = 1;
    salvarDia();                     // o banco também volta para o dia 1
}

/** Grava o dia atual do personagem escolhido. */
private static void salvarDia() {
    if (personagem != null) {
        new ForgeiroController().salvarDia(personagem.getId(), dia);
    }
}

/** Toda saída da caverna passa por aqui: sobe o dia, cobra o aluguel e volta à vila. */
public static void sairDaCaverna() throws IOException {
    encerrarExpedicao();
    visitasCaverna++;
    dia++;

    if (!cobrarAluguel()) {          // não conseguiu pagar: o personagem é pego e excluído
        pegoNome = personagem == null ? "O personagem" : personagem.getNome();
        pegoDia = dia;
        pegoValor = 1 * dia;
        int idPego = personagem == null ? -1 : personagem.getId();
        reiniciarJogo();
        if (idPego >= 0) {
            new ForgeiroController().deletarforgeiro(idPego);
        }
        personagem = null;
        setRoot("pego");
        return;
    }
    salvarDia();                     // só salva depois de pagar o aluguel
    setRoot("vila");
}

/** Devolve false se o jogador não conseguiu pagar (perdeu o jogo). */
private static boolean cobrarAluguel() {
    if (dia % DIAS_ALUGUEL != 0 || personagem == null) {
        return true;
    }
    int valor = 1 * dia;             // taxa = 1 * número de dias
    String texto = String.format(Locale.forLanguageTag("pt-BR"), "R$ %.2f", (double) valor);

    boolean pagou = new ForgeiroController().pagarAluguel(personagem.getId(), valor);

    if (pagou) {
        Alert aviso = new Alert(AlertType.INFORMATION);
        aviso.setTitle("Aluguel pago");
        aviso.setHeaderText(null);
        aviso.setContentText("Dia " + dia + ": você pagou " + texto + " de aluguel.");
        aviso.showAndWait();
    }
    return pagou;
}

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