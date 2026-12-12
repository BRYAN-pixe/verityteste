package com.mycompany.jogo.classes;

import java.text.Normalizer;

/**
 *
 * @author Bryan
 */
public class Rocha {

    public static final int VIDA_MINIMA = 10;

    
    private String nome_roc;
    private int material;
    private double tamanho;
    private double dureza;
    private double quantidade;
    private double valor;

    public Rocha(String nome_roc, int material, double tamanho, double dureza, double quantidade, double valor) {
        this.nome_roc = nome_roc;
        this.material = material;
        this.tamanho = tamanho;
        this.dureza = dureza;
        this.quantidade = quantidade;
        this.valor = valor;
    }

    public Rocha(String nome_roc, int material) {
        this.nome_roc = nome_roc;
        this.material = material;
    }

    public Rocha() {
    }

    public Rocha(String nome_roc, double tamanho, double dureza, double quantidade, double valor) {
        this.nome_roc = nome_roc;
        this.tamanho = tamanho;
        this.dureza = dureza;
        this.quantidade = quantidade;
        this.valor = valor;
    }
    
    

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Rocha{");
        sb.append("nome_roc=").append(nome_roc);
        sb.append(", material=").append(material);
        sb.append(", tamanho=").append(tamanho);
        sb.append(", dureza=").append(dureza);
        sb.append(", quantidade=").append(quantidade);
        sb.append(", valor=").append(valor);
        sb.append('}');
        return sb.toString();
    }

    
    
    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getNome_roc() {
        return nome_roc;
    }

    public void setNome_roc(String nome_roc) {
        this.nome_roc = nome_roc;
    }

    public int getMaterial() {
        return material;
    }

    public void setMaterial(int material) {
        this.material = material;
    }

    public double getTamanho() {
        return tamanho;
    }

    public void setTamanho(double tamanho) {
        this.tamanho = tamanho;
    }

    public double getDureza() {
        return dureza;
    }

    public void setDureza(double dureza) {
        this.dureza = dureza;
    }
      public double valorDe(int quantidade) {
        return valor * quantidade;
    }

    public Equipamento criarEquipamento(String tipo, int dono) {
        return criarEquipamento(tipo, dono, 1.0);
    }

    public Equipamento criarEquipamento(String tipo, int dono, double fatorDurabilidade) {
        return new Equipamento(tipo + "_" + nome_roc.toLowerCase(), (int) Math.round(dureza), tipo, valor * 10 * fatorDurabilidade, 0, dono);
    }

    public int getVida() {
        return Math.max((int) Math.round(dureza * 10), VIDA_MINIMA);
    }

    public int vidaNoNivel(int nivel) {
        return getVida() * (1 + Math.max(nivel, 1) / 5);
    }

    public String getColuna() {
        if (nome_roc == null) {
            return "";
        }
        return Normalizer.normalize(nome_roc, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .trim()
                .toLowerCase();
    }

    public double getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(double quantidade) {
        this.quantidade = quantidade;
    }
    
     
}

