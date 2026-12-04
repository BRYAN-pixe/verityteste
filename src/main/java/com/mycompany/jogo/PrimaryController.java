package com.mycompany.jogo;

import com.mycompany.jogo.controllers.RochaController;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class PrimaryController {

    @FXML
    private void switchTonovojogo() throws IOException {
        App.setRoot("novojogo");
     
    }
        @FXML
    private void switchtMine() throws IOException {
        App.setRoot("minerios");
     
    }
          @FXML
    private void switchtequip() throws IOException {
        App.setRoot("equip");
     
    }
}
