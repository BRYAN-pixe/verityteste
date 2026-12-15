package com.mycompany.jogo;

import com.mycompany.jogo.classes.Equipamento;
import com.mycompany.jogo.classes.Rocha;
import com.mycompany.jogo.controllers.BatalhaController;
import com.mycompany.jogo.controllers.EquipamentoController;
import com.mycompany.jogo.controllers.ForgeiroController;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.layout.HBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

public class VilaController {

    ForgeiroController forgeiroc = new ForgeiroController();
    BatalhaController batalha = new BatalhaController();
    EquipamentoController equipamentoc = new EquipamentoController();

      Random random = new Random();

        int numero = random.nextInt(100) + 1;

    @FXML private HBox menuLoja;
    @FXML private Label lblStatus;

@FXML
public void initialize() {
    atualizarStatus();
}

private void atualizarStatus() {
    if (lblStatus == null) {
        return;
    }
    int dinheiro = App.personagem == null ? 0
            : forgeiroc.listarInventario(App.personagem.getId()).getOrDefault("dinheiro", 0);
    int proximoAluguel = (App.dia / App.DIAS_ALUGUEL + 1) * App.DIAS_ALUGUEL;

    lblStatus.setText("Dia " + App.dia
            + "\nDinheiro: " + String.format(Locale.forLanguageTag("pt-BR"), "R$ %.2f", (double) dinheiro)
            + "\nAluguel no dia " + proximoAluguel + ": R$ " + proximoAluguel);
}

    @FXML
    private void caverna() throws IOException {
        App.encerrarExpedicao();
        App.cavernaSelecionada = null;
        App.cavernasDisponiveis = Cavernas.sortearTres();
        App.setRoot("cavernas");
    }
  
    public boolean escolherEquipamento(String tipo, String pergunta) {
        App.equipamento = null;
        if (App.personagem == null) {
            return true;
        }

        List<Equipamento> disponiveis = new ArrayList<>();
        List<String> opcoes = new ArrayList<>();
        for (Equipamento e : equipamentoc.listarPorDono(App.personagem.getId())) {
            if (e.getTipo() != null && e.getTipo().equalsIgnoreCase(tipo)) {
                disponiveis.add(e);
                opcoes.add(e.getNome_equi() + " #" + e.getId_equi()
                        + " (capacidade " + e.getNivel_equi() + ", durabilidade " + (int) e.getDurabilidade() + ")");
            }
        }
        if (opcoes.isEmpty()) {
            return true;
        }

        ChoiceDialog<String> escolha = new ChoiceDialog<>(opcoes.get(0), opcoes);
        escolha.setTitle("Equipamento");
        escolha.setHeaderText(null);
        escolha.setContentText(pergunta);
        Optional<String> escolhido = escolha.showAndWait();
        if (!escolhido.isPresent()) {
            return false;
        }
        App.equipamento = disponiveis.get(opcoes.indexOf(escolhido.get()));
        return true;
    }

    @FXML
    private void loja() {
        menuLoja.setVisible(true);
        menuLoja.setManaged(true);
    }
    @FXML private void floresta() throws IOException{
        if (escolherEquipamento("machado", "Qual machado você quer usar?")) {
            App.setRoot("floresta");
        }
    }
    @FXML private void forja() throws IOException{
        App.setRoot("forja");
    }
    @FXML private void compra()throws IOException{
        App.setRoot("loja");
    }
    

    @FXML
    private void vender() {
    if (App.personagem == null) {
        aviso("Nenhum personagem foi escolhido.");
        return;
    }
    int idPersonagem = App.personagem.getId();

    Map<String, Integer> inventario = forgeiroc.listarInventario(idPersonagem);
    List<Rocha> rochas = new ArrayList<>();  
    List<String> opcoes = new ArrayList<>();

    for (Rocha r : batalha.listarRochas()) {
        int quantidade = inventario.getOrDefault(r.getColuna(), 0);
        if (quantidade > 0) {
            rochas.add(r);
            opcoes.add(r.getNome_roc() + " (" + quantidade + ")");
        }
    }

    int madeira = inventario.getOrDefault("madeira", 0);
    if (madeira > 0) {
        rochas.add(null);
        opcoes.add("Madeira (" + madeira + ")");
    }

    if (opcoes.isEmpty()) {
        aviso("Seu inventário está vazio.");
        return;
    }

    ChoiceDialog<String> escolhaItem = new ChoiceDialog<>(opcoes.get(0), opcoes);
    escolhaItem.setTitle("Vender");
    escolhaItem.setHeaderText(null);
    escolhaItem.setContentText("Escolha o item:");
    Optional<String> escolhido = escolhaItem.showAndWait();
    if (!escolhido.isPresent()) {
        return;
    }

    Rocha rocha = rochas.get(opcoes.indexOf(escolhido.get()));
    boolean vendendoMadeira = (rocha == null);
    String nomeItem = vendendoMadeira ? "Madeira" : rocha.getNome_roc();
    int disponivel = vendendoMadeira ? madeira : inventario.get(rocha.getColuna());

    List<Integer> quantidades = new ArrayList<>();
    for (int i = disponivel; i >= 1; i--) {   // maior quantidade primeiro
        quantidades.add(i);
    }
    ChoiceDialog<Integer> escolhaQuantidade = new ChoiceDialog<Integer>(quantidades.get(0), quantidades);
    escolhaQuantidade.setTitle("Vender");
    escolhaQuantidade.setHeaderText(null);
    escolhaQuantidade.setContentText("Quantidade de " + nomeItem + " (você tem " + disponivel + "):");
    Optional<Integer> quantidade = escolhaQuantidade.showAndWait();
    if (!quantidade.isPresent()) {
        return;
    }

    boolean vendeu;
    double total;
    if (vendendoMadeira) {
        vendeu = forgeiroc.venderMadeira(idPersonagem, quantidade.get());
        total = ForgeiroController.PRECO_MADEIRA * quantidade.get();
    } else {
        vendeu = forgeiroc.venderDoInventario(idPersonagem, rocha, quantidade.get());
        total = rocha.valorDe(quantidade.get());
    }

    if (vendeu) {
        String ganho = String.format(Locale.forLanguageTag("pt-BR"), "R$ %.2f", total);
        aviso("Você vendeu " + quantidade.get() + " de " + nomeItem + " e recebeu " + ganho + ".");
    } else {
        aviso("Não foi possível vender: quantidade insuficiente no inventário.");
    }
    atualizarStatus();
}
    @FXML private void inventario() {
    if (App.personagem == null) {
        aviso("Nenhum personagem foi escolhido.");
        return;
    }
    int id = App.personagem.getId();
    Map<String, Integer> itens = forgeiroc.listarInventario(id);

    StringBuilder texto = new StringBuilder();
    texto.append("Jogador: ").append(App.personagem.getNome()).append("\n\n");

    texto.append("MINÉRIOS\n");
    boolean temMinerio = false;
    for (Rocha r : batalha.listarRochas()) {
        int quantidade = itens.getOrDefault(r.getColuna(), 0);
        if (quantidade > 0) {
            texto.append("  ").append(r.getNome_roc()).append(": ").append(quantidade).append("\n");
            temMinerio = true;
        }
    }
    if (!temMinerio) {
        texto.append("  (nenhum minério)\n");
    }

    int madeira = itens.getOrDefault("madeira", 0);
    if (madeira > 0) {
        texto.append("\nMADEIRA\n  ").append(madeira).append("\n");
    }

    texto.append("\nEQUIPAMENTOS\n");
    List<Equipamento> equipamentos = equipamentoc.listarPorDono(id);
    if (equipamentos.isEmpty()) {
        texto.append("  (nenhum equipamento)\n");
    }
    for (Equipamento e : equipamentos) {
        texto.append("  ").append(e.getNome_equi()).append(" #").append(e.getId_equi())
             .append(" [").append(e.getTipo()).append("]")
             .append(" - capacidade ").append(e.getNivel_equi())
             .append(", durabilidade ").append((int) e.getDurabilidade())
             .append("\n");
    }

    TextArea area = new TextArea(texto.toString());
    area.setEditable(false);
    area.setWrapText(true);
    area.setPrefRowCount(16);
    area.setPrefColumnCount(34);

    Alert janela = new Alert(AlertType.INFORMATION);
    janela.setTitle("Inventário");
    janela.setHeaderText(null);
    janela.getDialogPane().setContent(area);
    janela.showAndWait();
}

    private void aviso(String texto) {
        Alert aviso = new Alert(AlertType.INFORMATION);
        aviso.setTitle("Loja");
        aviso.setHeaderText(null);
        aviso.setContentText(texto);
        aviso.showAndWait();
    }
}
