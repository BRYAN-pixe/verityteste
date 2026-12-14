package com.mycompany.jogo.controllers;

import com.mycompany.jogo.DAOS.BatalhaDAO;
import com.mycompany.jogo.classes.ClasseJogo;
import com.mycompany.jogo.classes.Equipamento;
import com.mycompany.jogo.classes.Forgeiro;
import com.mycompany.jogo.classes.Rocha;
import java.sql.SQLException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

public class BatalhaController {

    public enum Estado { SEM_BATALHA, EM_ANDAMENTO, VITORIA, DERROTA }
    
      public enum Tamanho {
        PEQUENA("pequena", 1), MEDIA("média", 2), GRANDE("grande", 4);

        private final String nome;
        private final int multiplicador;

        Tamanho(String nome, int multiplicador) {
            this.nome = nome;
            this.multiplicador = multiplicador;
        }

        public String getNome() { return nome; }
        public int getMultiplicador() { return multiplicador; }
    }

    public static final int CUSTO_GOLPE = 8;
    public static final int VIDA_ARVORE = 50;
    public static final int CUSTO_ARVORE = 2;
    public static final int VIDA_ESCAVACAO = 80;
    public static final int VIDA_GENO = 300;
    public static final int DUREZA_GENO = 11;

    private boolean geno;



    private final BatalhaDAO dao;
    private final Random random;

    private Rocha rocha;
    private String nomeHeroi;
    private int danoHeroi;
    private int vidaHeroi;
    private Tamanho arvore;
    private Equipamento equipamento;
    private int durabilidade;
    private int golpesDados;
    private int vidaMaxHeroi;
    private int vidaRocha;
    private int vidaInicialRocha;
    private boolean escavacao;
    private Rocha recompensa;
    private Estado estado = Estado.SEM_BATALHA;
    private String mensagem = "";
    private double larpHeroi;
    private double capacidadeHeroi;
    private int quantidadeGanha;
    private boolean limitadoPelaCapacidade;

    public BatalhaController() {
        this(new BatalhaDAO(), new Random());
    }

    public BatalhaController(BatalhaDAO dao) {
        this(dao, new Random());
    }

    public BatalhaController(BatalhaDAO dao, Random random) {
        this.dao = dao;
        this.random = random;
    }

   
    public List<Rocha> listarRochas() {
        try {
            List<Rocha> lista = dao.listarRochas();
            lista.sort(Comparator.comparingDouble(Rocha::getValor));
            return lista;
        } catch (SQLException e) {
            System.out.println(e);
            mensagem = "Erro ao acessar o banco: " + e.getMessage();
            return new ArrayList<>();
        }
    }

    public List<String> listarNomes() {
        List<String> nomes = new ArrayList<>();
        for (Rocha r : listarRochas()) {
            nomes.add(r.getNome_roc());
        }
        return nomes;
    }

    public List<Rocha> sortearRochas(int quantidade) {
        List<Rocha> todas = listarRochas();
        Collections.shuffle(todas, random);
        return new ArrayList<>(todas.subList(0, Math.min(quantidade, todas.size())));
    }

    /** Sorteia rochas somente entre os minérios permitidos pela caverna escolhida. */
    public List<Rocha> sortearRochas(int quantidade, List<String> nomesPermitidos) {
        List<Rocha> disponiveis = new ArrayList<>();
        if (nomesPermitidos == null || nomesPermitidos.isEmpty()) return disponiveis;
        List<String> nomesNormalizados = new ArrayList<>();
        for (String nome : nomesPermitidos) nomesNormalizados.add(normalizar(nome));
        for (Rocha rocha : listarRochas()) {
            if (nomesNormalizados.contains(normalizar(rocha.getNome_roc()))) disponiveis.add(rocha);
        }
        Collections.shuffle(disponiveis, random);
        return new ArrayList<>(disponiveis.subList(0, Math.min(quantidade, disponiveis.size())));
    }

    
    public boolean iniciarBatalha(String nomeRocha, Forgeiro heroi) {
        return iniciarBatalha(nomeRocha, heroi, null);
    }

    public boolean iniciarBatalha(String nomeRocha, Forgeiro heroi, Equipamento equipamento) {
        return iniciarBatalha(nomeRocha, heroi, equipamento, -1);
    }

    /**
     * Inicia a batalha começando com a energia que o herói ainda tem
     * (energiaAtual &lt; 0 = energia cheia).
     */
    public boolean iniciarBatalha(String nomeRocha, Forgeiro heroi, Equipamento equipamento, int energiaAtual) {
        if (heroi == null) {
            mensagem = "Nenhum personagem foi escolhido.";
            return false;
        }
        String procurado = normalizar(nomeRocha);
        if (procurado.isEmpty()) {
            mensagem = "Escolha uma rocha.";
            return false;
        }

        List<Rocha> rochas;
        try {
            rochas = dao.listarRochas();
        } catch (SQLException e) {
            System.out.println(e);
            mensagem = "Erro ao acessar o banco: " + e.getMessage();
            return false;
        }

        for (Rocha r : rochas) {
            if (normalizar(r.getNome_roc()).equals(procurado)) {
                iniciar(r, heroi, equipamento, energiaAtual);
                return true;
            }
        }
        mensagem = "Rocha \"" + nomeRocha.trim() + "\" não encontrada.";
        return false;
    }

    public void iniciar(Rocha novaRocha, Forgeiro heroi) {
        iniciar(novaRocha, heroi, null);
    }

    public void iniciar(Rocha novaRocha, Forgeiro heroi, Equipamento equipamento) {
        iniciar(novaRocha, heroi, equipamento, -1);
    }

    public void iniciar(Rocha novaRocha, Forgeiro heroi, Equipamento equipamento, int energiaAtual) {
        rocha = novaRocha;
        arvore = null;
        escavacao = false;
        geno = false;
        int nivel = prepararHeroi(heroi, equipamento, energiaAtual);

        vidaInicialRocha = rocha.vidaNoNivel(nivel);
        vidaRocha = vidaInicialRocha;
        estado = Estado.EM_ANDAMENTO;
        mensagem = "A rocha " + rocha.getNome_roc() + " bloqueia o caminho! (" + vidaRocha + " de vida)";
    }

    public boolean iniciarArvore(Tamanho tamanho, Forgeiro heroi) {
        return iniciarArvore(tamanho, heroi, null);
    }

    public boolean iniciarArvore(Tamanho tamanho, Forgeiro heroi, Equipamento equipamento) {
        if (heroi == null) {
            mensagem = "Nenhum personagem foi escolhido.";
            return false;
        }
        rocha = null;
        arvore = tamanho;
        escavacao = false;
        geno = false;
        int nivel = prepararHeroi(heroi, equipamento);

        vidaInicialRocha = VIDA_ARVORE * tamanho.getMultiplicador();
        vidaRocha = vidaInicialRocha;
        estado = Estado.EM_ANDAMENTO;
        mensagem = "A árvore " + tamanho.getNome() + " bloqueia o caminho! (" + vidaRocha + " de vida)";
        return true;
    }
    public boolean iniciarEscavacao(Forgeiro heroi, Equipamento equipamento) {
        return iniciarEscavacao(heroi, equipamento, -1);
    }

    public boolean iniciarEscavacao(Forgeiro heroi, Equipamento equipamento, int energiaAtual) {
    if (heroi == null) {
        mensagem = "Nenhum personagem foi escolhido.";
        return false;
    }
    rocha = null;
    arvore = null;
    escavacao = true;
    recompensa = null;
    geno = false;
    prepararHeroi(heroi, equipamento, energiaAtual);

    vidaInicialRocha = VIDA_ESCAVACAO;
    vidaRocha = vidaInicialRocha;
    estado = Estado.EM_ANDAMENTO;
    mensagem = "Você começa a cavar o tesouro! (" + vidaRocha + " de vida)";
    return true;
     }
    public boolean iniciarGeno(Forgeiro heroi, Equipamento equipamento, int energiaAtual) {
    if (heroi == null) {
        mensagem = "Nenhum personagem foi escolhido.";
        return false;
    }
    rocha = new Rocha("Geno", 0, 0, DUREZA_GENO, 0, 0);  // só a dureza 11 importa
    arvore = null;
    escavacao = false;
    geno = true;
    recompensa = null;
    prepararHeroi(heroi, equipamento, energiaAtual);

    vidaInicialRocha = VIDA_GENO;
    vidaRocha = vidaInicialRocha;
    estado = Estado.EM_ANDAMENTO;
    mensagem = "O Geno bloqueia o caminho! (" + vidaRocha + " de vida, dureza " + DUREZA_GENO + ")";
    return true;
}

public boolean isGeno() { return geno; }

    private int prepararHeroi(Forgeiro heroi, Equipamento equipamento) {
        return prepararHeroi(heroi, equipamento, -1);
    }

    private int prepararHeroi(Forgeiro heroi, Equipamento equipamento, int energiaAtual) {
        this.equipamento = equipamento;
        nomeHeroi = heroi.getNome() == null ? "Mineiro" : heroi.getNome();
        larpHeroi = heroi.getLarp();
        capacidadeHeroi = heroi.getCapacidade();

        int capacidade = equipamento == null ? 0 : equipamento.getNivel_equi();
        danoHeroi = Math.max((int) Math.round(heroi.getForca() + capacidade), 0);
        durabilidade = equipamento == null ? 0 : (int) Math.floor(equipamento.getDurabilidade());
        golpesDados = 0;

        vidaMaxHeroi = (int) Math.round(heroi.getEnergia());
        vidaHeroi = energiaAtual < 0 ? vidaMaxHeroi : Math.min(energiaAtual, vidaMaxHeroi);
        return Math.max(heroi.getNivel(), 1);
    }
    /** quantidade do minério * (0,1 * larp do personagem), com no mínimo 1. */
    private int calcularQuantidade(Rocha r) {
        return Math.max((int) Math.round(r.getQuantidade() * (0.1 * larpHeroi)), 1);
    }

    /** Limite do total de cada minério no inventário. */
    public int getCapacidadeHeroi() { return (int) Math.round(capacidadeHeroi); }

    /** true se o total do minério bateu na capacidade e parte (ou tudo) não foi guardado. */
    public boolean isLimitadoPelaCapacidade() { return limitadoPelaCapacidade; }

    public int getQuantidadeGanha() { return quantidadeGanha; }


   public int getCusto() {
    if (escavacao) {
        return CUSTO_GOLPE;
    }
    if (arvore != null) {
        return CUSTO_ARVORE;
    }
    int dureza = rocha == null ? 0 : (int) Math.round(rocha.getDureza());
    int nivelEquip = equipamento == null ? 0 : equipamento.getNivel_equi();

    int multiplicador = dureza - nivelEquip;
    if (multiplicador <= 0) {
        multiplicador = 1;
    }
    return CUSTO_GOLPE * multiplicador;
}

    public String atacar() {
    if (estado != Estado.EM_ANDAMENTO) {
        mensagem = "Não há batalha em andamento.";
        return mensagem;
    }

    String tipo = geno ? "criatura" : (escavacao ? "escavação" : (arvore != null ? "árvore" : "rocha"));
    String nome = geno ? "Geno" : (escavacao ? "do tesouro" : (arvore != null ? arvore.getNome() : rocha.getNome_roc()));

    if (equipamento != null && durabilidade < 1) {
        estado = Estado.DERROTA;
        mensagem = "O equipamento " + equipamento.getNome_equi() + " quebrou e a " + tipo + " resistiu!";
        return mensagem;
    }

    int custo = getCusto();
    vidaHeroi -= custo;
    vidaRocha -= danoHeroi;

    String desgaste = "";
    if (equipamento != null) {
        durabilidade--;
        golpesDados++;
        desgaste = ", -1 de durabilidade (" + durabilidade + " restantes)";
    }

    StringBuilder log = new StringBuilder(nomeHeroi + " golpeia a " + tipo + " " + nome
            + ": -" + danoHeroi + " de vida da " + tipo + ", -" + custo + " de energia" + desgaste + ". "
            + Character.toUpperCase(tipo.charAt(0)) + tipo.substring(1) + " com " + getVidaRocha() + " de vida.");

    if (vidaRocha <= 0) {
        estado = Estado.VITORIA;
        String fim = geno ? " foi derrotada!"
                : (arvore != null ? " foi derrubada!" : (escavacao ? " foi concluída!" : " foi quebrada!"));
        log.append("\nA ").append(tipo).append(" ").append(nome).append(fim);
    } else if (vidaHeroi < custo) {
        estado = Estado.DERROTA;
        log.append("\n").append(nomeHeroi).append(" ficou sem energia e a ").append(tipo).append(" resistiu!");
    } else if (equipamento != null && durabilidade < 1) {
        estado = Estado.DERROTA;
        log.append("\nO equipamento ").append(equipamento.getNome_equi())
           .append(" quebrou e a ").append(tipo).append(" resistiu!");
    }
    mensagem = log.toString();
    return mensagem;
}

    public boolean salvarDesgaste() {
        if (equipamento == null || golpesDados == 0) {
            return true;
        }
        try {
            dao.gastarDurabilidade(equipamento.getId_equi(), golpesDados);
            // mantém o objeto em memória igual ao banco (a caverna continua usando o mesmo equipamento)
            equipamento.setDurabilidade(Math.max(equipamento.getDurabilidade() - golpesDados, 0));
            golpesDados = 0;
            return true;
        } catch (SQLException e) {
            System.out.println(e);
            mensagem = "Erro ao salvar o desgaste do equipamento: " + e.getMessage();
            return false;
        }
    }
 
public boolean equipamentoQuebrou() {
    return equipamento != null && durabilidade < 1;
}


public boolean excluirEquipamentoQuebrado() {
    if (!equipamentoQuebrou()) {
        return true;
    }
    try {
        dao.excluirEquipamento(equipamento.getId_equi());
        golpesDados = 0; // não há mais o que salvar de desgaste
        return true;
    } catch (SQLException e) {
        System.out.println(e);
        mensagem = "Erro ao excluir o equipamento quebrado: " + e.getMessage();
        return false;
    }
}

    public boolean guardarNoInventario(int idPersonagem) {
    if (estado != Estado.VITORIA || rocha == null || geno) {
        mensagem = "Só é possível guardar a rocha depois de vencer a batalha.";
        return false;
    }
    try {
        int qtd = calcularQuantidade(rocha);
        quantidadeGanha = dao.guardarNoInventarioLimitado(idPersonagem, rocha, qtd, getCapacidadeHeroi());
        limitadoPelaCapacidade = quantidadeGanha < qtd;
        return true;
    } catch (SQLException e) {
        System.out.println(e);
        mensagem = "Erro ao guardar no inventário: " + e.getMessage();
        return false;
    }
}


    public boolean guardarMadeira(int idPersonagem) {
        if (estado != Estado.VITORIA || arvore == null) {
            mensagem = "Só é possível guardar a madeira depois de derrubar uma árvore.";
            return false;
        }
        try {
            dao.guardarMadeira(idPersonagem, getMadeiraGanha());
            return true;
        } catch (SQLException e) {
            System.out.println(e);
            mensagem = "Erro ao guardar a madeira: " + e.getMessage();
            return false;
        }
    }

    public boolean guardarRecompensaEscavacao(int idPersonagem, List<String> nomesPermitidos) {
    if (estado != Estado.VITORIA || !escavacao) {
        mensagem = "Só é possível pegar o prêmio depois de concluir a escavação.";
        return false;
    }
    List<Rocha> sorteada = sortearRochas(1, nomesPermitidos);
    if (sorteada.isEmpty()) {
        mensagem = "Nenhum minério do Luxo mesclado foi encontrado no banco de dados.";
        return false;
    }
    Rocha premio = sorteada.get(0);
    try {
        int qtd = calcularQuantidade(premio);
        quantidadeGanha = dao.guardarNoInventarioLimitado(idPersonagem, premio, qtd, getCapacidadeHeroi());
        limitadoPelaCapacidade = quantidadeGanha < qtd;
        recompensa = premio;
        return true;
    } catch (SQLException e) {
        System.out.println(e);
        mensagem = "Erro ao guardar o prêmio: " + e.getMessage();
        return false;
    }
}


public Rocha getRecompensa() { return recompensa; }
public boolean isEscavacao() { return escavacao; }
    

    public Equipamento getEquipamento() { return equipamento; }
    public int getDurabilidade() { return durabilidade; }

    public int getMadeiraGanha() { return arvore == null ? 0 : arvore.getMultiplicador(); }

    public Estado getEstado() { return estado; }
    public String getMensagem() { return mensagem; }
    public String getNomeHeroi() { return nomeHeroi; }
    public int getDanoHeroi() { return danoHeroi; }
    public int getVidaHeroi() { return Math.max(vidaHeroi, 0); }
    public int getVidaMaxHeroi() { return vidaMaxHeroi; }
    public String getNomeRocha() {
    if (escavacao) {
        return "Tesouro enterrado";
    }
    if (arvore != null) {
        return "Árvore " + arvore.getNome();
    }
    return rocha == null ? "" : rocha.getNome_roc();
}
    public int getVidaRocha() { return Math.max(vidaRocha, 0); }
    public int getVidaInicialRocha() { return vidaInicialRocha; }

    private static String normalizar(String texto) {
        if (texto == null) {
            return "";
        }
        return Normalizer.normalize(texto, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .trim()
                .toLowerCase();
    }
    
}