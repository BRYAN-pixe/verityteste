package com.mycompany.jogo.classes;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** Representa uma caverna disponível para mineração. */
public class Caverna {
    private final String nome;
    private final double chance;
    private final String imagem;
    private final String descricao;
    private final List<String> minerios;

    public Caverna(String nome, double chance, String imagem, String descricao, String... minerios) {
        this.nome = nome;
        this.chance = chance;
        this.imagem = imagem;
        this.descricao = descricao;
        this.minerios = Collections.unmodifiableList(Arrays.asList(minerios));
    }

    public String getNome() { return nome; }
    public double getChance() { return chance; }
    public String getImagem() { return imagem; }
    public String getDescricao() { return descricao; }
    public List<String> getMinerios() { return minerios; }

    public String getChanceFormatada() {
        return (chance == Math.rint(chance)
                ? String.format(java.util.Locale.forLanguageTag("pt-BR"), "%.0f", chance)
                : String.format(java.util.Locale.forLanguageTag("pt-BR"), "%.2f", chance)) + "%";
    }
}
