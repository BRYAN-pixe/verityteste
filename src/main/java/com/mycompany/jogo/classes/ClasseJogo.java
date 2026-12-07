package com.mycompany.jogo.classes;

/**
 * Status de combate de cada classe, no modelo do Otto: vida e dano, com +10%
 * a cada nível. A vida do personagem é a energia que ele gasta a cada golpe.
 * Para criar uma classe nova é só adicionar uma linha aqui.
 */
public enum ClasseJogo {
    MINERADOR(50, 25),
    FORGEIRO(70, 15),
    LENHADOR(55, 20);

    private final int vidaBase;
    private final int danoBase;

    ClasseJogo(int vidaBase, int danoBase) {
        this.vidaBase = vidaBase;
        this.danoBase = danoBase;
    }

    public int vidaMax(int nivel) { return porNivel(vidaBase, nivel); }
    public int dano(int nivel) { return porNivel(danoBase, nivel); }

    private static int porNivel(int base, int nivel) {
        return (int) Math.round(base * Math.pow(1.1, Math.max(nivel, 1) - 1));
    }

    /** Converte o texto salvo no banco ("Minerador", "Forgeiro"...). Desconhecida vira Minerador. */
    public static ClasseJogo de(String nome) {
        if (nome != null) {
            for (ClasseJogo c : values()) {
                if (c.name().equalsIgnoreCase(nome.trim())) {
                    return c;
                }
            }
        }
        return MINERADOR;
    }
}
