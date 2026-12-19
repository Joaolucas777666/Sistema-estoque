package src;

import java.util.Scanner;

public class desafioWhile2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int quantidadedenotas = 0;
        double totalnotas = 0;
        double nota = 0;

        while (nota != -1) {
            System.out.println("digite sua nota: ");
            nota = entrada.nextDouble();
            if (nota <= 10 && nota >= 0) {
                totalnotas += nota;
                quantidadedenotas++;
            } else if (nota != -1) {
                System.out.println("digite uma nota valida");
            }

        }
        double media = totalnotas / quantidadedenotas;
        System.out.println("a media é de " + media);

    }
}
