package src;

import java.util.Scanner;

public class WhileDeterminado2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String valor = " ";
        while (!valor.equalsIgnoreCase("sair")) {
            System.out.println("diz ae: ");
            valor = entrada.nextLine();

        }

        entrada.close();
    }

}
