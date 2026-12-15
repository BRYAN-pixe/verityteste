package com.mycompany.jogo;

import java.io.IOException;
import java.util.Locale;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

/** Tela de fim de jogo: o aluguel não foi pago, o personagem foi pego e excluído. */
public class PegoController {

    @FXML private Label lblDetalhe;

    @FXML
    public void initialize() {
        String valor = String.format(Locale.forLanguageTag("pt-BR"), "R$ %.2f", (double) App.pegoValor);
        lblDetalhe.setText("No dia " + App.pegoDia + " você não conseguiu pagar o aluguel de " + valor
                + ".\n\nOs cobradores vieram te buscar.\n\n"
                + App.pegoNome + " foi pego e excluido do banco.");
    }

    @FXML
    private void voltar() throws IOException {
        App.setRoot("inicio");
    }
}
