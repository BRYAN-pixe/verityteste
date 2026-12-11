package com.mycompany.jogo;


import java.util.Random;

public class GeradorAleatorio {
    public static void main(String[] args) {
        Random random = new Random();

        int numero = random.nextInt(100) + 1;

        System.out.println("Numero aleatorio: " + numero);
    }
}