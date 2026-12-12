package com.mycompany.jogo;

import com.mycompany.jogo.controllers.BatalhaController;
import com.mycompany.jogo.controllers.BatalhaController.Estado;
import com.mycompany.jogo.controllers.BatalhaController.Tamanho;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextArea;

/**
 *
 * @author SAMSUNG
 */
public class FlorestaController {

    BatalhaController batalha = new BatalhaController();
    private boolean encerrada = false;

    @FXML private Node painelArvores;
    @FXML private Node painelBatalha;
    @FXML private Label lblAviso;

    @FXML private Label lblNomeArvore;
    @FXML private Label lblVida;
    @FXML private Label lblHeroi;
    @FXML private ProgressBar barVida;
    @FXML private ProgressBar barHeroi;
    @FXML private Button btnAtacar;
    @FXML private TextArea txtLog;

    @FXML public void initialize() {
        mostrar(painelArvores, true);
        mostrar(painelBatalha, false);
    }

    @FXML private void pequena() { iniciar(Tamanho.PEQUENA); }
    @FXML private void media() { iniciar(Tamanho.MEDIA); }
    @FXML private void grande() { iniciar(Tamanho.GRANDE); }

    private void iniciar(Tamanho tamanho) {
        if (batalha.iniciarArvore(tamanho, App.personagem, App.equipamento)) {
            lblAviso.setText("");
            txtLog.clear();
            log(batalha.getMensagem());
            if (batalha.getEquipamento() != null) {
                log("Equipamento: " + batalha.getEquipamento().getNome_equi()
                        + " (durabilidade " + batalha.getDurabilidade() + ")");
            }
            mostrar(painelArvores, false);
            mostrar(painelBatalha, true);
            atualizarTela();
        } else {
            lblAviso.setText(batalha.getMensagem());
        }
    }

    @FXML private void atacar() throws IOException {
        log(batalha.atacar());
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

    String erroDesgaste = "";
    String avisoQuebrado = "";

    if (batalha.equipamentoQuebrou()) {
        String nomeEquip = batalha.getEquipamento().getNome_equi();
        if (batalha.excluirEquipamentoQuebrado()) {
            App.equipamento = null;
            avisoQuebrado = "\nO equipamento " + nomeEquip + " quebrou e foi excluído.";
        } else {
            erroDesgaste = "\n" + batalha.getMensagem();
        }
    } else if (!batalha.salvarDesgaste()) {
        erroDesgaste = "\n" + batalha.getMensagem();
    }

    String texto;
    if (batalha.getEstado() == Estado.VITORIA) {
        int madeira = batalha.getMadeiraGanha();
        if (batalha.guardarMadeira(App.personagem.getId())) {
            texto = "Você derrubou a árvore e ganhou " + madeira + " de madeira! Ela foi para o seu inventário.";
        } else {
            texto = "Você derrubou a árvore, mas não foi possível guardar a madeira.\n" + batalha.getMensagem();
        }
    } else {
        texto = "Você perdeu a batalha e saiu da floresta.";
    }

    texto += avisoQuebrado + erroDesgaste;

    Alert aviso = new Alert(AlertType.INFORMATION);
    aviso.setTitle("Fim da batalha");
    aviso.setHeaderText(null);
    aviso.setContentText(texto);
    aviso.showAndWait();

    App.setRoot("vila");
}

    private void atualizarTela() {
        lblNomeArvore.setText(batalha.getNomeRocha());
        lblVida.setText("Vida da árvore: " + batalha.getVidaRocha());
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
