package com.mycompany.jogo.controllers;

import com.mycompany.jogo.DAOS.BatalhaDAO;
import com.mycompany.jogo.classes.ClasseJogo;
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

    public static final int CUSTO_GOLPE = 8;

    private final BatalhaDAO dao;
    private final Random random;

    private Rocha rocha;
    private String nomeHeroi;
    private int danoHeroi;
    private int vidaHeroi;
    private int vidaMaxHeroi;
    private int vidaRocha;
    private int vidaInicialRocha;
    private Estado estado = Estado.SEM_BATALHA;
    private String mensagem = "";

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

    
    public boolean iniciarBatalha(String nomeRocha, Forgeiro heroi) {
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
                iniciar(r, heroi);
                return true;
            }
        }
        mensagem = "Rocha \"" + nomeRocha.trim() + "\" não encontrada.";
        return false;
    }

    public void iniciar(Rocha novaRocha, Forgeiro heroi) {
        rocha = novaRocha;
        nomeHeroi = heroi == null || heroi.getNome() == null ? "Mineiro" : heroi.getNome();
        ClasseJogo classe = ClasseJogo.de(heroi == null ? null : heroi.getClasse());
        int nivel = heroi == null ? 1 : Math.max(heroi.getNivel(), 1);

        danoHeroi = classe.dano(nivel);
        vidaMaxHeroi = classe.vidaMax(nivel);
        vidaHeroi = vidaMaxHeroi;
        vidaInicialRocha = rocha.vidaNoNivel(nivel);
        vidaRocha = vidaInicialRocha;
        estado = Estado.EM_ANDAMENTO;
        mensagem = "A rocha " + rocha.getNome_roc() + " bloqueia o caminho! (" + vidaRocha + " de vida)";
    }


    public int getCusto() {
        int dureza = rocha == null ? 0 : (int) Math.round(rocha.getDureza());
        return (CUSTO_GOLPE * (10 + dureza) + 9) / 10;
    }

    public String atacar() {
        if (estado != Estado.EM_ANDAMENTO) {
            mensagem = "Não há batalha em andamento.";
            return mensagem;
        }

        int custo = getCusto();
        vidaHeroi -= custo;
        vidaRocha -= danoHeroi;

        StringBuilder log = new StringBuilder(nomeHeroi + " golpeia a rocha " + rocha.getNome_roc()
                + ": -" + danoHeroi + " de vida da rocha, -" + custo + " de energia. "
                + "Rocha com " + getVidaRocha() + " de vida.");

        if (vidaRocha <= 0) {
            estado = Estado.VITORIA;
            log.append("\nA rocha ").append(rocha.getNome_roc()).append(" foi quebrada!");
        } else if (vidaHeroi < custo) {
            estado = Estado.DERROTA;
            log.append("\n").append(nomeHeroi).append(" ficou sem energia e a rocha resistiu!");
        }
        mensagem = log.toString();
        return mensagem;
    }

   
    public boolean guardarNoInventario(int idPersonagem) {
        if (estado != Estado.VITORIA || rocha == null) {
            mensagem = "Só é possível guardar a rocha depois de vencer a batalha.";
            return false;
        }
        try {
            dao.guardarNoInventario(idPersonagem, rocha);
            return true;
        } catch (SQLException e) {
            System.out.println(e);
            mensagem = "Erro ao guardar no inventário: " + e.getMessage();
            return false;
        }
    }


    public Estado getEstado() { return estado; }
    public String getMensagem() { return mensagem; }
    public String getNomeHeroi() { return nomeHeroi; }
    public int getDanoHeroi() { return danoHeroi; }
    public int getVidaHeroi() { return Math.max(vidaHeroi, 0); }
    public int getVidaMaxHeroi() { return vidaMaxHeroi; }
    public String getNomeRocha() { return rocha == null ? "" : rocha.getNome_roc(); }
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
