package com.mycompany.jogo;

import com.mycompany.jogo.classes.Caverna;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** Cadastro e sorteio ponderado das cavernas. */
public final class Cavernas {
    private Cavernas() { }

    public static List<Caverna> todas() {
        List<Caverna> cavernas = new ArrayList<>();
        cavernas.add(new Caverna("Caverna comum", 50.0, "comum.png",
                "Uma caverna comum, sem características ambientais extraordinárias.", "Pedra", "Ferro", "Prata", "Ouro"));
        cavernas.add(new Caverna("Rochas borbulhantes", 20.0, "borbulhantes.png",
                "Uma caverna extremamente quente, mas sem a presença de um vulcão.", "Pedra", "Ouro", "Platina"));
        cavernas.add(new Caverna("Lagos rasos", 10.0, "rasos.png",
                "Uma caverna com lagos cuja profundidade máxima é de 3 metros.", "Pedra", "Rubi", "Prata"));
        cavernas.add(new Caverna("Freezer rochoso", 8.0, "rochoso.png",
                "Uma caverna de temperaturas extremamente baixas.", "Pedra", "Gelóide", "Ferro", "Platina"));
        cavernas.add(new Caverna("Profundeza intocada", 4.0, "intocada.png",
                "Uma caverna profunda que nunca havia sido encontrada anteriormente.", "Pedra", "Raionita", "Esmeralda", "Diamante"));
        cavernas.add(new Caverna("Águas profundas", 2.0, "profundas.png",
                "Uma caverna recheada de água, com profundidades de pelo menos 3 metros.", "Pedra", "Ouro", "Platina", "Diamante", "Aurius"));
        cavernas.add(new Caverna("Fossa anciã", 2.0, "ancia.png",
                "Uma caverna antiga que já foi explorada por outros antes de você.", "Pedra", "Ouro", "Magnetar"));
        cavernas.add(new Caverna("Caverna vulcânica", 2.0, "vulcanica.png",
                "Uma caverna localizada abaixo de um vulcão ou nas proximidades dele.", "Lavita", "Pedra", "Vulcanite"));
        cavernas.add(new Caverna("Restos titânicos", 1.0, "titanicos.png",
                "Uma falsa caverna: o interior de uma criatura morta há milênios.", "Pedra", "Fóxurus", "Prata", "Organilite"));
        cavernas.add(new Caverna("Tesouro empoeirado", 0.95, "empoeirado.png",
                "Uma caverna que sempre guarda um tesouro escondido.", "Pedra", "Ouro", "Prata", "Ferro"));
        cavernas.add(new Caverna("Luxo mesclado", 0.05, "mesclado.png",
                "Uma caverna extremamente rara, valiosa e repleta de minérios raros.", "Divinus", "Magnetar", "Aurius", "Diamante"));
        return cavernas;
    }

    /** Sorteia opções distintas, recalculando o peso entre as opções restantes. */
    public static List<Caverna> sortearTres() {
        return sortearTres(new Random());
    }

    static List<Caverna> sortearTres(Random random) {
        List<Caverna> restantes = todas();
        List<Caverna> sorteadas = new ArrayList<>();
        for (int i = 0; i < 3 && !restantes.isEmpty(); i++) {
            double total = 0.0;
            for (Caverna c : restantes) total += c.getChance();
            double valor = random.nextDouble() * total;
            for (int j = 0; j < restantes.size(); j++) {
                valor -= restantes.get(j).getChance();
                if (valor < 0) {
                    sorteadas.add(restantes.remove(j));
                    break;
                }
            }
        }
        return sorteadas;
    }
}
