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
import com.mycompany.jogo.classes.Equipamento;
import java.util.ArrayList;

public class CaveController {

    private static final int QUANTIDADE_ROCHAS = 4;

    RochaController controller1 = new RochaController();
    BatalhaController batalha = new BatalhaController();
    private boolean encerrada = false;
    private static final String CAVERNA_TESOURO = "Tesouro empoeirado";
    private static final String CAVERNA_LUXO = "Luxo mesclado";

    VilaController vila = new VilaController();

    @FXML private VBox raiz;
    @FXML private Label lblTitulo;
    @FXML private Node painelRochas;
    @FXML private Node painelBatalha;
    @FXML private HBox caixaRochas;
    @FXML private Label lblAviso;
    @FXML private Label lblExpedicao;
    @FXML private Button btnTrocarCaverna;

    /** Picareta escolhida ao entrar; a pá (escavação) é usada só durante o tesouro. */
    private Equipamento picareta;
    /** Cartão da rocha em andamento; sai da tela quando ela é minerada. */
    private Button cartaoAtual;

    @FXML private ImageView imgRocha;
    @FXML private Label lblNomeMinerio;
    @FXML private Label lblVida;
    @FXML private Label lblHeroi;
    @FXML private ProgressBar barVida;
    @FXML private ProgressBar barHeroi;
    @FXML private Button btnAtacar;
    @FXML private TextArea txtLog;

    @FXML public void initialize() {
        picareta = App.equipamento;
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

boolean cavernaTesouro = App.cavernaSelecionada != null && CAVERNA_TESOURO.equals(App.cavernaSelecionada.getNome());

    int quantidade = cavernaTesouro ? QUANTIDADE_ROCHAS - 1 : QUANTIDADE_ROCHAS;

List<Rocha> sorteadas = batalha.sortearRochas(quantidade, mineriosPermitidos);
if (sorteadas.isEmpty()) {
    lblAviso.setText("Nenhum minério desta caverna foi encontrado no banco de dados.");
}
     for (Rocha rocha : sorteadas) {
    caixaRochas.getChildren().add(criarCartao(rocha));
     }
     if (cavernaTesouro) {
    caixaRochas.getChildren().add(criarCartaoTesouro());
     }

      mostrar(painelRochas, true);
      mostrar(painelBatalha, false);
      atualizarExpedicao();
 }

private Button criarCartaoTesouro() {
    ImageView imagem = new ImageView(carregarImagem("Pa"));
    imagem.setFitHeight(150);
    imagem.setPreserveRatio(true);

    Button cartao = new Button("Cavar tesouro", imagem);
    cartao.setContentDisplay(ContentDisplay.TOP);
    cartao.getStyleClass().add("rocha-button");
    cartao.setOnAction(e -> iniciarEscavacao(cartao));
    return cartao;
}

private void iniciarEscavacao(Button cartao) {
    Equipamento anterior = picareta;          // a picareta escolhida antes

    if (!vila.escolherEquipamento("pa", "Qual pá você quer usar?")) {
        App.equipamento = anterior;           // cancelou: mantém a picareta
        return;
    }
    if (App.equipamento == null) {
        App.equipamento = anterior;
        lblAviso.setText("Você precisa de uma pá para cavar o tesouro. Forje uma na forja.");
        return;
    }

    if (batalha.iniciarEscavacao(App.personagem, App.equipamento, App.energiaCaverna)) {
        cartaoAtual = cartao;
        lblAviso.setText("");
        txtLog.clear();
        log(batalha.getMensagem());
        log("Equipamento: " + batalha.getEquipamento().getNome_equi()
                + " (durabilidade " + batalha.getDurabilidade() + ")");
        imgRocha.setImage(carregarImagem("Pa"));
        mostrar(painelRochas, false);
        mostrar(painelBatalha, true);
        atualizarTela();
    } else {
        App.equipamento = anterior;
        lblAviso.setText(batalha.getMensagem());
    }
}

private List<String> mineriosLuxoMesclado() {
    for (Caverna c : Cavernas.todas()) {
        if (CAVERNA_LUXO.equals(c.getNome())) {
            return c.getMinerios();
        }
    }
    return new ArrayList<>();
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
        cartao.setOnAction(e -> iniciarBatalha(rocha.getNome_roc(), cartao));
        return cartao;
    }

    private Image carregarImagem(String nome) {
        URL url = getClass().getResource("imagens/" + nome + ".png");
        return url == null ? null : new Image(url.toExternalForm());
    }

    private void iniciarBatalha(String nome, Button cartao) {
        App.equipamento = picareta;
        if (batalha.iniciarBatalha(nome, App.personagem, App.equipamento, App.energiaCaverna)) {
            cartaoAtual = cartao;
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

    String erroDesgaste = "";
    String avisoQuebrado = "";
    boolean escavou = batalha.isEscavacao();

    if (batalha.equipamentoQuebrou()) {
        String nomeEquip = batalha.getEquipamento().getNome_equi();
        if (batalha.excluirEquipamentoQuebrado()) {
            App.equipamento = null;
            if (!escavou) {
                picareta = null;   // a picareta quebrou: o resto da caverna é no braço
            }
            avisoQuebrado = "\nO equipamento " + nomeEquip + " quebrou e foi excluído.";
        } else {
            erroDesgaste = "\n" + batalha.getMensagem();
        }
    } else if (!batalha.salvarDesgaste()) {
        erroDesgaste = "\n" + batalha.getMensagem();
    }
        if (batalha.isGeno() && batalha.getEstado() == Estado.VITORIA) {
        Alert vitoria = new Alert(AlertType.INFORMATION);
        vitoria.setTitle("VITÓRIA!");
        vitoria.setHeaderText("Você derrotou o Geno!");
        vitoria.setContentText("Depois de " + App.ANDAR_GENO + " andares, você consegui pegar o genos e pagar o alugel!"
                + avisoQuebrado + erroDesgaste);
        vitoria.showAndWait();

        App.reiniciarJogo();
        App.setRoot("inicio");   // se preferir fechar o jogo: Platform.exit();
        return;
    }

    String texto;
    if (batalha.getEstado() == Estado.VITORIA) {
        if (App.personagem == null) {
            texto = "Você venceu, mas nenhum personagem foi escolhido para receber o prêmio.";
        } else if (batalha.isEscavacao()) {
            if (batalha.guardarRecompensaEscavacao(App.personagem.getId(), mineriosLuxoMesclado())) {
                texto = "Você desenterrou o tesouro e encontrou " + batalha.getQuantidadeGanha() + "x "
                   + batalha.getRecompensa().getNome_roc() + "! Elas foram colocadas no seu inventário."
                   + avisoCapacidade(batalha.getRecompensa().getNome_roc());

            } else {
                texto = "Você desenterrou o tesouro, mas não foi possível guardar o prêmio.\n"
                        + batalha.getMensagem();
            }
        } else {
            String nome = batalha.getNomeRocha();
            if (batalha.guardarNoInventario(App.personagem.getId())) {
                texto = "Você venceu! " + batalha.getQuantidadeGanha() + "x " + nome + " foram colocadas no seu inventário."
                        + avisoCapacidade(nome);
            } else {
                texto = "Você venceu, mas não foi possível guardar a rocha " + nome
                        + " no inventário.\n" + batalha.getMensagem();
            }
        }
    } else {
        texto = "Você perdeu a batalha e saiu da caverna.";
    }

    boolean venceu = batalha.getEstado() == Estado.VITORIA && App.personagem != null;
    boolean continua = false;

    if (venceu) {
        // a energia que sobrou vale para a próxima rocha, até o jogador sair da caverna
        App.energiaCaverna = batalha.getVidaHeroi();
        App.mineriosDesdeTroca++;
        int max = batalha.getVidaMaxHeroi();
        if (App.energiaCaverna <= 0) {
            texto += "\nVocê ficou sem energia e precisou sair da caverna.";
        } else {
            continua = true;
            texto += "\nEnergia restante: " + App.energiaCaverna + " / " + max + ".";
            if (App.mineriosDesdeTroca >= App.MINERIOS_PARA_TROCAR) {
                texto += "\nVocê já pode escolher outra caverna!";
            }
        }
    }

    texto += avisoQuebrado + erroDesgaste;

    Alert aviso = new Alert(AlertType.INFORMATION);
    aviso.setTitle(continua ? "Rocha minerada" : "Fim da batalha");
    aviso.setHeaderText(null);
    aviso.setContentText(texto);
    aviso.showAndWait();

    if (continua) {
        voltarParaRochas();
        return;
    }
    sairDaCaverna();
}

private String avisoCapacidade(String nome) {
    if (!batalha.isLimitadoPelaCapacidade()) {
        return "";
    }
    return "\nSua capacidade é " + batalha.getCapacidadeHeroi() + ": você só carrega até "
            + batalha.getCapacidadeHeroi() + " de " + nome + " e o que passou disso ficou para trás.";
}

/** Mantém o jogador na caverna: tira a rocha minerada da tela e volta à escolha. */
private void voltarParaRochas() {
    if (cartaoAtual != null) {
        caixaRochas.getChildren().remove(cartaoAtual);
        cartaoAtual = null;
    }
    App.equipamento = picareta;
    encerrada = false;
    txtLog.clear();
    lblAviso.setText(caixaRochas.getChildren().isEmpty()
            ? "Você minerou todas as rochas desta caverna. Saia ou escolha outra caverna."
            : "");
    mostrar(painelBatalha, false);
    mostrar(painelRochas, true);
    atualizarExpedicao();
}

private void atualizarExpedicao() {
    if (App.personagem == null) {
        lblExpedicao.setText("");
        btnTrocarCaverna.setDisable(true);
        return;
    }
    int max = (int) Math.round(App.personagem.getEnergia());
    int atual = App.energiaCaverna < 0 ? max : Math.min(App.energiaCaverna, max);
    int faltam = Math.max(App.MINERIOS_PARA_TROCAR - App.mineriosDesdeTroca, 0);
    lblExpedicao.setText("Andar: " + App.andar + " / " + App.ANDAR_GENO
            + "   |   Energia: " + atual + " / " + max + "   |   "
            + (faltam == 0
                ? "Você pode escolher outra caverna"
                : "Minérios para trocar de caverna: " + App.mineriosDesdeTroca + " / " + App.MINERIOS_PARA_TROCAR));
    btnTrocarCaverna.setDisable(faltam > 0);
}

/** Sai da caverna: a energia volta a ser cheia na próxima entrada. */
private void sairDaCaverna() throws IOException {
    // App.sairDaCaverna já encerra a expedição, passa o dia, cobra o aluguel
    // e abre a vila (ou a tela "pego"); não pode abrir outra tela depois dela
    App.sairDaCaverna();
}

@FXML private void sair() throws IOException {
    sairDaCaverna();
}

/** A cada 2 minérios o jogador pode ir para outra caverna sem perder a energia atual. */
@FXML private void trocarCaverna() throws IOException {
    if (App.mineriosDesdeTroca < App.MINERIOS_PARA_TROCAR) {
        return;
    }
    App.mineriosDesdeTroca = 0;
    App.andar++;

    if (App.andar >= App.ANDAR_GENO) {
        iniciarBatalhaGeno();
        return;
    }

    App.cavernaSelecionada = null;
    App.cavernasDisponiveis = Cavernas.sortearTres();
    App.equipamento = picareta;
    App.setRoot("cavernas");
}

/** Andar 11: batalha automática contra o Geno, sem escolher rocha. */
private void iniciarBatalhaGeno() {
    App.equipamento = picareta;
    if (batalha.iniciarGeno(App.personagem, App.equipamento, App.energiaCaverna)) {
        cartaoAtual = null;
        encerrada = false;
        lblAviso.setText("");
        lblTitulo.setText("ANDAR " + App.andar + " - GENO");
        txtLog.clear();
        log("Você chegou ao andar " + App.andar + "! O Geno surge das profundezas...");
        log(batalha.getMensagem());
        if (batalha.getEquipamento() != null) {
            log("Equipamento: " + batalha.getEquipamento().getNome_equi()
                    + " (durabilidade " + batalha.getDurabilidade() + ")");
        }
        imgRocha.setImage(carregarImagem("geno"));
        mostrar(painelRochas, false);
        mostrar(painelBatalha, true);
        atualizarTela();
    } else {
        lblAviso.setText(batalha.getMensagem());
    }
}


    private void atualizarTela() {
        lblNomeMinerio.setText(batalha.getNomeRocha());
        lblVida.setText((batalha.isGeno() ? "Vida do Geno: "
        : batalha.isEscavacao() ? "Vida do tesouro: " : "Vida da rocha: ")
        + batalha.getVidaRocha());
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
