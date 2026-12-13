package com.mycompany.jogo.classes;

import java.util.List;
import java.util.Random;

public class OfertaLoja {

    public static final String[] TIPOS = {"machado", "picareta", "pa"};
    public static final double FATOR_DURABILIDADE = 0.5;
    public static final int MULTIPLICADOR_PRECO = 5;

    private final Equipamento equipamento;
    private final double preco;
    private final int visita;
    private final int idPersonagem;
    private boolean vendida;

    public OfertaLoja(Equipamento equipamento, double preco, int visita, int idPersonagem) {
        this.equipamento = equipamento;
        this.preco = preco;
        this.visita = visita;
        this.idPersonagem = idPersonagem;
    }

    public static OfertaLoja sortear(List<Rocha> rochas, int idPersonagem, int visita, Random random) {
        if (rochas == null || rochas.isEmpty()) {
            return null;
        }
        Rocha rocha = rochas.get(random.nextInt(rochas.size()));
        String tipo = TIPOS[random.nextInt(TIPOS.length)];
        Equipamento equipamento = rocha.criarEquipamento(tipo, idPersonagem, FATOR_DURABILIDADE);
        return new OfertaLoja(equipamento, rocha.getValor() * MULTIPLICADOR_PRECO, visita, idPersonagem);
    }

    public boolean valeAgora(int visitaAtual, int idPersonagemAtual) {
        return visita == visitaAtual && idPersonagem == idPersonagemAtual;
    }

    public Equipamento getEquipamento() { return equipamento; }
    public double getPreco() { return preco; }
    public boolean isVendida() { return vendida; }
    public void vender() { vendida = true; }
}
