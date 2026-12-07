package com.mycompany.jogo.classes;

/**
 *
 * @author Bryan
 */
public class Forgeiro {
    
    private String nome;
    private int id;
    private double larp;
    private String classe;
    private int nivel;
    private double forca;
    private double velocidade;
    private double capacidade;
    private double energia;
    private String genero;

    public Forgeiro(String nome, int id, double larp, String classe, int nivel, double forca, double velocidade, double capacidade, double energia, String genero) {
        this.nome = nome;
        this.id = id;
        this.larp = larp;
        this.classe = classe;
        this.nivel = nivel;
        this.forca = forca;
        this.velocidade = velocidade;
        this.capacidade = capacidade;
        this.energia = energia;
        this.genero = genero;
    }

    public Forgeiro(String nome, int id) {
        this.nome = nome;
        this.id = id;
    }

    public Forgeiro(int id, int nivel) {
        this.id = id;
        this.nivel = nivel;
    }
    

    public Forgeiro(String nome, double larp, String classe, int nivel, double forca, double velocidade, double capacidade, double energia, String genero) {
        this.nome = nome;
        this.larp = larp;
        this.classe = classe;
        this.nivel = nivel;
        this.forca = forca;
        this.velocidade = velocidade;
        this.capacidade = capacidade;
        this.energia = energia;
        this.genero = genero;
    }
    
    

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Forgeiro{");
        sb.append("nome=").append(nome);
        sb.append(", id=").append(id);
        sb.append(", larp=").append(larp);
        sb.append(", classe=").append(classe);
        sb.append(", nivel=").append(nivel);
        sb.append(", forca=").append(forca);
        sb.append(", velocidade=").append(velocidade);
        sb.append(", capacidade=").append(capacidade);
        sb.append(", energia=").append(energia);
        sb.append(", genero=").append(genero);
        sb.append('}');
        return sb.toString();
    }
    
    

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getLarp() {
        return larp;
    }

    public void setLarp(double larp) {
        this.larp = larp;
    }

    public String getClasse() {
        return classe;
    }

    public void setClasse(String classe) {
        this.classe = classe;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public double getForca() {
        return forca;
    }

    public void setForca(double forca) {
        this.forca = forca;
    }

    public double getVelocidade() {
        return velocidade;
    }

    public void setVelocidade(double velocidade) {
        this.velocidade = velocidade;
    }

    public double getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(double capacidade) {
        this.capacidade = capacidade;
    }

    public double getEnergia() {
        return energia;
    }

    public void setEnergia(double energia) {
        this.energia = energia;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    
    
}