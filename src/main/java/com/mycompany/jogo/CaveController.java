package com.mycompany.jogo;

import com.mycompany.jogo.classes.Rocha;
import com.mycompany.jogo.classes.Caverna;
import com.mycompany.jogo.controllers.BatalhaController;
import com.mycompany.jogo.controllers.BatalhaController.Estado;
import com.mycompany.jogo.controllers.RochaController;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class CaveController {

    private static final int QUANTIDADE_ROCHAS = 4;

    RochaController controller1 = new RochaController();
    BatalhaController batalha = new BatalhaController();
    private boolean encerrada = false;

    @FXML private VBox raiz;
    @FXML private Label lblTitulo;
    @FXML private Node painelRochas;
    @FXML private Node painelBatalha;
    @FXML private HBox caixaRochas;
    @FXML private Label lblAviso;

    @FXML private ImageView imgRocha;
    @FXML private Label lblNomeMinerio;
    @FXML private Label lblVida;
    @FXML private Label lblHeroi;
    @FXML private ProgressBar barVida;
    @FXML private ProgressBar barHeroi;
    @FXML private Button btnAtacar;
    @FXML private TextArea txtLog;

    @FXML public void initialize() {
        configurarCaverna();
        if (batalha.listarNomes().isEmpty()) {
            controller1.insPedra();
            controller1.insFerro();
            controller1.insPrata();
            controller1.insOuro();
            controller1.insPlatina();
            controller1.insRubi();
            controller1.insGeloide();
            controller1.insEsmeralda();
            controller1.insVulcanite();
            controller1.insOrganilite();
            controller1.insFoxurus();
            controller1.insRaionita();
            controller1.insDiamante();
            controller1.insAurius();
            controller1.insLavita();
            controller1.insMagnetar();
            controller1.insDivinus();
        }

        List<String> mineriosPermitidos = App.cavernaSelecionada == null
                ? java.util.Arrays.asList("Pedra", "Ferro", "Prata", "Ouro")
                : App.cavernaSelecionada.getMinerios();
        List<Rocha> sorteadas = batalha.sortearRochas(QUANTIDADE_ROCHAS, mineriosPermitidos);
        if (sorteadas.isEmpty()) {
            lblAviso.setText("Nenhum minério desta caverna foi encontrado no banco de dados.");
        }
        for (Rocha rocha : sorteadas) {
            caixaRochas.getChildren().add(criarCartao(rocha));
        }

        mostrar(painelRochas, true);
        mostrar(painelBatalha, false);
    }



    private void configurarCaverna() {
        Caverna caverna = App.cavernaSelecionada;
        String imagem = caverna == null ? "comum.png" : caverna.getImagem();
        String nome = caverna == null ? "Comum" : caverna.getNome();
        raiz.setStyle("-fx-background-image: url('/com/mycompany/jogo/imagens/" + imagem + "'); "
                + "-fx-background-size: cover; -fx-background-position: center; -fx-background-repeat: no-repeat;");
        lblTitulo.setText("CAVERNA: " + nome.toUpperCase(java.util.Locale.ROOT));
    }

    private Button criarCartao(Rocha rocha) {
        ImageView imagem = new ImageView(carregarImagem(rocha.getNome_roc()));
        imagem.setFitHeight(150);
        imagem.setPreserveRatio(true);

        Button cartao = new Button(rocha.getNome_roc(), imagem);
        cartao.setContentDisplay(ContentDisplay.TOP);
        cartao.getStyleClass().add("rocha-button");
        cartao.setOnAction(e -> iniciarBatalha(rocha.getNome_roc()));
        return cartao;
    }

    private Image carregarImagem(String nome) {
        URL url = getClass().getResource("imagens/" + nome + ".png");
        return url == null ? null : new Image(url.toExternalForm());
    }

    private void iniciarBatalha(String nome) {
        if (batalha.iniciarBatalha(nome, App.personagem, App.equipamento)) {
            lblAviso.setText("");
            txtLog.clear();
            log(batalha.getMensagem());
            if (batalha.getEquipamento() != null) {
                log("Equipamento: " + batalha.getEquipamento().getNome_equi()
                        + " (durabilidade " + batalha.getDurabilidade() + ")");
            }
            imgRocha.setImage(carregarImagem(nome));
            mostrar(painelRochas, false);
            mostrar(painelBatalha, true);
            atualizarTela();
        } else {
            lblAviso.setText(batalha.getMensagem());
        }
    }


    @FXML private void atacar() throws IOException { jogar(batalha.atacar()); }

    private void jogar(String resultado) throws IOException {
        log(resultado);
        atualizarTela();
        if (batalha.getEstado() != Estado.EM_ANDAMENTO) {
            finalizar();
        }
    }


    private void finalizar() throws IOException {
        if (encerrada) {
            return;
        }
        encerrada = true;

        boolean desgasteSalvo = batalha.salvarDesgaste();
        String erroDesgaste = desgasteSalvo ? "" : "\n" + batalha.getMensagem();

        String texto;
        if (batalha.getEstado() == Estado.VITORIA) {
            String nome = batalha.getNomeRocha();
            if (App.personagem == null) {
                texto = "Você venceu, mas nenhum personagem foi escolhido para receber a rocha.";
            } else if (batalha.guardarNoInventario(App.personagem.getId())) {
                texto = "Você venceu! A rocha " + nome + " foi colocada no seu inventário.";
            } else {
                texto = "Você venceu, mas não foi possível guardar a rocha " + nome
                        + " no inventário.\n" + batalha.getMensagem();
            }
        } else {
            texto = "Você perdeu a batalha e saiu da caverna.";
        }

        texto += erroDesgaste;

        Alert aviso = new Alert(AlertType.INFORMATION);
        aviso.setTitle("Fim da batalha");
        aviso.setHeaderText(null);
        aviso.setContentText(texto);
        aviso.showAndWait();

        App.setRoot("vila"); 
    }


    private void atualizarTela() {
        lblNomeMinerio.setText(batalha.getNomeRocha());
        lblVida.setText("Vida da rocha: " + batalha.getVidaRocha());
        barVida.setProgress(proporcao(batalha.getVidaRocha(), batalha.getVidaInicialRocha()));

        lblHeroi.setText("Energia de " + batalha.getNomeHeroi() + ": "
                + batalha.getVidaHeroi() + " / " + batalha.getVidaMaxHeroi());
        barHeroi.setProgress(proporcao(batalha.getVidaHeroi(), batalha.getVidaMaxHeroi()));

        btnAtacar.setText("ATACAR\n-" + batalha.getDanoHeroi() + " vida | " + batalha.getCusto() + " energia"
                + (batalha.getEquipamento() != null ? " | 1 durabilidade" : ""));
        btnAtacar.setDisable(batalha.getEstado() != Estado.EM_ANDAMENTO);
    }

    private double proporcao(int atual, int maximo) {
        return maximo <= 0 ? 0 : Math.min(1.0, atual / (double) maximo);
    }

    private void log(String texto) {
        txtLog.appendText(texto + "\n");
    }

    private void mostrar(Node no, boolean visivel) {
        no.setVisible(visivel);
        no.setManaged(visivel);
    }
}
