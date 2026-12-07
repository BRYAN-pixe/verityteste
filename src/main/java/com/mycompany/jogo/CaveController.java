package com.mycompany.jogo;

import com.mycompany.jogo.classes.Rocha;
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

/**
 * Tela da caverna: mostra 4 rochas sorteadas, o jogador escolhe uma e luta contra ela.
 * Vencendo, a rocha vai para o inventário do personagem; vencendo ou perdendo,
 * ele sai da caverna e volta para a vila.
 *
 * @author SAMSUNG
 */
public class CaveController {

    private static final int QUANTIDADE_ROCHAS = 4;

    RochaController controller1 = new RochaController();
    BatalhaController batalha = new BatalhaController();
    private boolean encerrada = false;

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
        // só cadastra os minérios se a tabela estiver vazia (evita duplicar a cada abertura da tela)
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

        List<Rocha> sorteadas = batalha.sortearRochas(QUANTIDADE_ROCHAS);
        if (sorteadas.isEmpty()) {
            lblAviso.setText("Nenhuma rocha encontrada (verifique a conexão com o banco).");
        }
        for (Rocha rocha : sorteadas) {
            caixaRochas.getChildren().add(criarCartao(rocha));
        }

        mostrar(painelRochas, true);
        mostrar(painelBatalha, false);
    }

    // ---------- rochas da caverna ----------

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
        URL url = getClass().getResource("imagens/" + nome.toLowerCase() + ".png");
        return url == null ? null : new Image(url.toExternalForm());
    }

    private void iniciarBatalha(String nome) {
        if (batalha.iniciarBatalha(nome, App.personagem)) {
            lblAviso.setText("");
            txtLog.clear();
            log(batalha.getMensagem());
            imgRocha.setImage(carregarImagem(nome));
            mostrar(painelRochas, false);
            mostrar(painelBatalha, true);
            atualizarTela();
        } else {
            lblAviso.setText(batalha.getMensagem());
        }
    }

    // ---------- ação ----------

    @FXML private void atacar() throws IOException { jogar(batalha.atacar()); }

    private void jogar(String resultado) throws IOException {
        log(resultado);
        atualizarTela();
        if (batalha.getEstado() != Estado.EM_ANDAMENTO) {
            finalizar();
        }
    }

    // ---------- fim da batalha ----------

    private void finalizar() throws IOException {
        if (encerrada) {
            return;
        }
        encerrada = true;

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

        Alert aviso = new Alert(AlertType.INFORMATION);
        aviso.setTitle("Fim da batalha");
        aviso.setHeaderText(null);
        aviso.setContentText(texto);
        aviso.showAndWait();

        App.setRoot("vila");   // vencendo ou perdendo, o jogador sai da caverna
    }

    // ---------- tela ----------

    private void atualizarTela() {
        lblNomeMinerio.setText(batalha.getNomeRocha());
        lblVida.setText("Vida da rocha: " + batalha.getVidaRocha());
        barVida.setProgress(proporcao(batalha.getVidaRocha(), batalha.getVidaInicialRocha()));

        lblHeroi.setText("Energia de " + batalha.getNomeHeroi() + ": "
                + batalha.getVidaHeroi() + " / " + batalha.getVidaMaxHeroi());
        barHeroi.setProgress(proporcao(batalha.getVidaHeroi(), batalha.getVidaMaxHeroi()));

        btnAtacar.setText("ATACAR\n-" + batalha.getDanoHeroi() + " vida | " + batalha.getCusto() + " energia");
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
