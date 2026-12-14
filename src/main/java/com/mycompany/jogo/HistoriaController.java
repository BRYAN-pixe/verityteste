package com.mycompany.jogo;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/** Introdução: 3 partes da história (lore1..3) e, por fim, a tela preta com as regras. */
public class HistoriaController {

    private static final String[] TEXTOS = {
        "Tudo começou com uma aposta pequena, só para se divertir. Uma vitória, depois outra, "
            + "e logo você já não conseguia mais parar. Cada moeda ganha era gasta na mesa seguinte, "
            + "e a sorte, que parecia sua amiga, era só uma isca.",

        "Então a sorte virou. Noite após noite, você perdeu tudo o que tinha: as economias, as "
            + "ferramentas e até a casa. Para tentar se recuperar, pegou dinheiro emprestado com quem "
            + "não perdoa atrasos. Quando percebeu, a dívida era grande demais para qualquer salário.",

        "Seus credores deram um aviso: ou a dívida é paga, ou você paga com algo muito pior. "
            + "Só existe uma saída: o Geno, o minério mais raro e valioso do mundo, escondido no fundo "
            + "das cavernas. Encontrá-lo é a única chance de se livrar da dívida e recomeçar a vida."
    };

    private static final String REGRAS =
          "REGRAS DO JOGO\n\n"
        + "• Escolha uma caverna e minere as rochas. Cada golpe gasta energia, e a energia que sobra "
        + "continua com você até sair da caverna.\n"
        + "• A cada 2 minérios coletados você pode ir para outra caverna, descendo um andar. "
        + "No andar " + App.ANDAR_GENO + " você enfrenta o Geno.\n"
        + "• Sair da caverna, perder a batalha ou ficar sem energia faz você voltar à vila. Cada saída "
        + "passa 1 dia e a energia volta ao máximo.\n"
        + "• Sua capacidade limita o total que você carrega de cada minério.\n"
        + "• Picaretas, machados e pás perdem durabilidade a cada golpe. Quando chegam a zero, quebram "
        + "e são perdidos.\n"
        + "• Venda minérios e madeira na vila, forje equipamentos e compre itens na loja. A poção mágica "
        + "sobe seu nível.\n\n"
        + "AVISOS IMPORTANTES\n\n"
        + "• A cada " + App.DIAS_ALUGUEL + " dias o aluguel é cobrado, e o valor é igual ao número do dia. "
        + "Se você não conseguir pagar, perde o jogo e recomeça do zero.\n"
        + "• Cuidado com a energia: uma rocha dura demais pode fazer você perder a batalha.\n"
        + "• Guarde dinheiro para o aluguel antes de gastar na loja.";

    @FXML private VBox raiz;
    @FXML private VBox caixaTexto;
    @FXML private Label lblTexto;
    @FXML private Button btnAvancar;

    private int parte = 0;

    @FXML
    public void initialize() {
        mostrarParte();
    }

    @FXML
    private void avancar() throws IOException {
        parte++;
        if (parte > TEXTOS.length) {      // depois das regras, vai para a vila
            App.setRoot("vila");
            return;
        }
        mostrarParte();
    }

    private void mostrarParte() {
        if (parte < TEXTOS.length) {
            raiz.setStyle("-fx-background-image: url('/com/mycompany/jogo/imagens/lore" + (parte + 1) + ".png'); "
                    + "-fx-background-size: cover; -fx-background-position: center; -fx-background-repeat: no-repeat;");
            lblTexto.setText(TEXTOS[parte]);
            caixaTexto.setStyle("-fx-background-color: rgba(0,0,0,0.65); -fx-background-radius: 12; -fx-padding: 22;");
            btnAvancar.setText("AVANÇAR");
        } else {
            raiz.setStyle("-fx-background-color: black;");
            lblTexto.setText(REGRAS);
            caixaTexto.setStyle("-fx-background-color: transparent; -fx-padding: 22;");
        }
    }
}
