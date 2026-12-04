package com.mycompany.jogo;

import com.mycompany.jogo.controllers.BatalhaController;
import com.mycompany.jogo.controllers.BatalhaController.Estado;
import com.mycompany.jogo.controllers.BatalhaController.Golpe;
import com.mycompany.jogo.controllers.RochaController;
import java.io.IOException;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

/**
 * Tela da caverna: o jogador digita o nome do minério e luta contra ele.
 *
 * @author SAMSUNG
 */
public class CaveController {

    RochaController controller1 = new RochaController();
    BatalhaController batalha = new BatalhaController();

    @FXML private Node painelEscolha;
    @FXML private Node painelBatalha;
    @FXML private TextField txtMinerio;
    @FXML private Label lblDisponiveis;
    @FXML private Label lblAviso;

    @FXML private Label lblNomeMinerio;
    @FXML private Label lblVida;
    @FXML private Label lblEnergia;
    @FXML private ProgressBar barVida;
    @FXML private ProgressBar barEnergia;
    @FXML private Button btnFraco;
    @FXML private Button btnMedio;
    @FXML private Button btnForte;
    @FXML private Button btnOutro;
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

        List<String> nomes = batalha.listarNomes();
        lblDisponiveis.setText(nomes.isEmpty()
                ? "Nenhum minério encontrado (verifique a conexão com o banco)."
                : "Minérios: " + String.join(", ", nomes));
        mostrar(painelEscolha, true);
        mostrar(painelBatalha, false);
    }

    // ---------- escolha ----------

    @FXML private void iniciar() {
        if (batalha.iniciarBatalha(txtMinerio.getText())) {
            lblAviso.setText("");
            txtLog.clear();
            log(batalha.getMensagem());
            mostrar(painelEscolha, false);
            mostrar(painelBatalha, true);
            atualizarTela();
        } else {
            lblAviso.setText(batalha.getMensagem());
        }
    }

    // ---------- golpes ----------

    @FXML private void golpeFraco() { usar(Golpe.FRACO); }
    @FXML private void golpeMedio() { usar(Golpe.MEDIO); }
    @FXML private void golpeForte() { usar(Golpe.FORTE); }

    private void usar(Golpe golpe) {
        log(batalha.golpear(golpe));
        atualizarTela();
    }

    @FXML private void escolherOutro() {
        batalha.desistir();
        txtMinerio.clear();
        mostrar(painelBatalha, false);
        mostrar(painelEscolha, true);
    }

    @FXML private void voltarMenu() throws IOException {
        App.setRoot("inicio");
    }

    // ---------- tela ----------

    private void atualizarTela() {
        lblNomeMinerio.setText(batalha.getNomeMinerio());
        lblVida.setText("Vida do minério: " + batalha.getVidaAtual() + " / " + batalha.getVidaMax());
        lblEnergia.setText("Energia: " + batalha.getEnergiaAtual() + " / " + BatalhaController.ENERGIA_INICIAL);
        barVida.setProgress(batalha.getVidaAtual() / (double) batalha.getVidaMax());
        barEnergia.setProgress(batalha.getEnergiaAtual() / (double) BatalhaController.ENERGIA_INICIAL);

        configurar(btnFraco, Golpe.FRACO);
        configurar(btnMedio, Golpe.MEDIO);
        configurar(btnForte, Golpe.FORTE);

        boolean terminou = batalha.getEstado() != Estado.EM_ANDAMENTO;
        btnOutro.setText(terminou ? "Escolher outro minério" : "Desistir");
    }

    private void configurar(Button botao, Golpe golpe) {
        int custo = batalha.getCusto(golpe);
        botao.setText(golpe.getNome() + "\n-" + golpe.getDano() + " vida | " + custo + " energia");
        boolean podeUsar = batalha.getEstado() == Estado.EM_ANDAMENTO
                && batalha.getEnergiaAtual() >= custo;
        botao.setDisable(!podeUsar);
    }

    private void log(String texto) {
        txtLog.appendText(texto + "\n");
    }

    private void mostrar(Node no, boolean visivel) {
        no.setVisible(visivel);
        no.setManaged(visivel);
    }
}
