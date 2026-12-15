package com.mycompany.jogo;

import com.mycompany.jogo.controllers.BatalhaController;
import com.mycompany.jogo.controllers.RochaController;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.*;


public class PrimaryController {
    RochaController controller1 = new RochaController();
    BatalhaController batalha = new BatalhaController();
    private boolean encerrada = false;

    @FXML
    private void switchTonovojogo() throws IOException {
        App.setRoot("novojogo");
     
    }
    @FXML
    private void switchToCavernas() throws IOException {
        // no menu inicial não há partida: abre só o catálogo (somente leitura)
        App.origemCatalogoCavernas = "inicio";
        App.setRoot("catalogo-cavernas");
    }
        @FXML
    private void switchtMine() throws IOException {
        App.setRoot("minerios");
     
    }
          @FXML
    private void switchtequip() throws IOException {
        App.setRoot("equip");
     
    }
    @FXML public void initialize() {
        // o menu inicial é "sem partida": nada de personagem ativo
        App.personagem = null;
        App.equipamento = null;
        App.encerrarExpedicao();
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
}
}

