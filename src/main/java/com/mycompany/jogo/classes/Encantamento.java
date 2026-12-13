package com.mycompany.jogo.classes;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public enum Encantamento {

    NIVEL(1), DURABILIDADE(2), TIPO(3);

    public enum Resultado { SUCESSO, JA_ENCANTADO, SEM_DINHEIRO, ERRO }

    private final int codigo;

    Encantamento(int codigo) {
        this.codigo = codigo;
    }

    public int getCodigo() { return codigo; }

    public static Encantamento sortear(Random random) {
        return values()[random.nextInt(values().length)];
    }

    public static String novoTipo(String atual, Random random) {
        List<String> opcoes = new ArrayList<>();
        for (String tipo : OfertaLoja.TIPOS) {
            if (!tipo.equalsIgnoreCase(atual)) {
                opcoes.add(tipo);
            }
        }
        return opcoes.get(random.nextInt(opcoes.size()));
    }

    public String resumo(Equipamento antes, String novoTipo) {
        switch (this) {
            case NIVEL:
                return "o nível subiu de " + antes.getNivel_equi() + " para " + (antes.getNivel_equi() + 1);
            case DURABILIDADE:
                return "a durabilidade foi dobrada (" + (int) antes.getDurabilidade() + " → " + (int) (antes.getDurabilidade() * 2) + ")";
            default:
                return "o tipo mudou de " + antes.getTipo() + " para " + novoTipo;
        }
    }
}
