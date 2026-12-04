package com.mycompany.jogo.controllers;

import com.mycompany.jogo.DAOS.BatalhaDAO;
import com.mycompany.jogo.classes.Rocha;
import java.sql.SQLException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Regras da batalha por turnos contra um minério.
 *
 * Vida do minério = dureza * 10 (mínimo de 10, para a Pedra de dureza 0 não
 * nascer já quebrada). Cada golpe gasta energia do personagem e tira vida do
 * minério. Quanto mais duro o minério, mais cara fica a energia do golpe.
 *
 * @author SAMSUNG
 */
public class BatalhaController {

    public enum Golpe {
        FRACO("Golpe Fraco", 5, 3),
        MEDIO("Golpe Médio", 12, 6),
        FORTE("Golpe Forte", 30, 12);

        private final String nome;
        private final int dano;
        private final int custoBase;

        Golpe(String nome, int dano, int custoBase) {
            this.nome = nome;
            this.dano = dano;
            this.custoBase = custoBase;
        }

        public String getNome() { return nome; }
        public int getDano() { return dano; }
        public int getCustoBase() { return custoBase; }
    }

    public enum Estado { SEM_BATALHA, EM_ANDAMENTO, VITORIA, DERROTA }

    public static final int ENERGIA_INICIAL = 100;
    public static final int VIDA_MINIMA = 10;

    private final BatalhaDAO dao;

    private Rocha rocha;
    private int vidaMax;
    private int vidaAtual;
    private int energiaAtual;
    private Estado estado = Estado.SEM_BATALHA;
    private String mensagem = "";

    public BatalhaController() {
        this(new BatalhaDAO());
    }

    public BatalhaController(BatalhaDAO dao) {
        this.dao = dao;
    }

    // ---------- escolha do minério ----------

    /** Minérios cadastrados, do mais barato para o mais caro. */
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

    /** Procura o minério pelo nome (sem diferenciar maiúsculas nem acentos) e inicia a batalha. */
    public boolean iniciarBatalha(String nomeDigitado) {
        String procurado = normalizar(nomeDigitado);
        if (procurado.isEmpty()) {
            mensagem = "Digite o nome do minério.";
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
                rocha = r;
                vidaMax = Math.max((int) Math.round(r.getDureza() * 10), VIDA_MINIMA);
                vidaAtual = vidaMax;
                energiaAtual = ENERGIA_INICIAL;
                estado = Estado.EM_ANDAMENTO;
                mensagem = "Batalha iniciada contra " + r.getNome_roc()
                        + "! Vida do minério: " + vidaMax + ".";
                return true;
            }
        }

        mensagem = "Minério \"" + nomeDigitado.trim() + "\" não encontrado.";
        return false;
    }

    // ---------- turnos ----------

    /** Energia gasta pelo golpe contra o minério atual (arredondada para cima). */
    public int getCusto(Golpe golpe) {
        int dureza = rocha == null ? 0 : (int) Math.round(rocha.getDureza());
        return (golpe.getCustoBase() * (10 + dureza) + 9) / 10;
    }

    public String golpear(Golpe golpe) {
        if (estado != Estado.EM_ANDAMENTO) {
            mensagem = "Não há batalha em andamento.";
            return mensagem;
        }

        int custo = getCusto(golpe);
        if (energiaAtual < custo) {
            mensagem = "Energia insuficiente para " + golpe.getNome() + " (precisa de " + custo + ").";
            verificarDerrota();
            return mensagem;
        }

        energiaAtual -= custo;
        vidaAtual = Math.max(0, vidaAtual - golpe.getDano());
        mensagem = golpe.getNome() + ": -" + golpe.getDano() + " de vida do minério, -" + custo + " de energia.";

        if (vidaAtual == 0) {
            estado = Estado.VITORIA;
            mensagem += " " + rocha.getNome_roc() + " foi quebrado! Você minerou o material.";
        } else {
            verificarDerrota();
        }
        return mensagem;
    }

    private void verificarDerrota() {
        int menorCusto = Integer.MAX_VALUE;
        for (Golpe g : Golpe.values()) {
            menorCusto = Math.min(menorCusto, getCusto(g));
        }
        if (vidaAtual > 0 && energiaAtual < menorCusto) {
            estado = Estado.DERROTA;
            mensagem += " Sua energia acabou e o minério resistiu. Você perdeu!";
        }
    }

    public void desistir() {
        estado = Estado.SEM_BATALHA;
        rocha = null;
    }

    // ---------- getters para a tela ----------

    public Estado getEstado() { return estado; }
    public String getMensagem() { return mensagem; }
    public int getVidaMax() { return vidaMax; }
    public int getVidaAtual() { return vidaAtual; }
    public int getEnergiaAtual() { return energiaAtual; }
    public String getNomeMinerio() { return rocha == null ? "" : rocha.getNome_roc(); }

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