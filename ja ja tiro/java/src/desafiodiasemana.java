
import java.util.Scanner;

public class desafiodiasemana {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("digite um dia da semana: ");

        String dia = entrada.nextLine().trim().toLowerCase();

        System.out.println("[" + dia + "]");

        if (dia.equals("segunda")) {
            System.out.println("2");
        } else if (dia.equals("terça") || dia.equals("terca")) {
            System.out.println("3");
        } else if (dia.equals("quarta")) {
            System.out.println("4");
        } else if (dia.equals("quinta")) {
            System.out.println("5");
        } else if (dia.equals("sexta")) {
            System.out.println("6");
        } else if (dia.equals("sabado")) {
            System.out.println("7");
        } else if (dia.equals("domingo")) {
            System.out.println("1");
        } else {
            System.out.println("digite ago valido");
        }
    }

}
