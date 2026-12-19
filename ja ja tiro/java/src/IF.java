package src;

import java.util.Scanner;

public class IF {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("informe a media: ");

        double media = entrada.nextDouble();

        if (media <= 10 && media >= 7.0) {
            System.out.println("aprovado");
            System.out.println("parabens");
        }

        if (media >= 0 && media < 7.0) {
            System.out.println("recuperação");

        }
        entrada.close();
    }
}
