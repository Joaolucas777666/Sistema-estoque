package fundamentos;

import java.util.Scanner;

public class console {
    public static void main(String[] args) {
        System.out.print("bom");
        System.out.print(" dia\n\n\"");

        System.out.println("bom");
        System.out.println("dia");
        System.err.printf("megasena: %d %d %d %d %d %d\n", 1, 2, 3, 4, 5, 6);
        System.err.printf("salario: %1.1f\n", 1234.5678);
        System.out.printf("nome: %s\n", "joao");
        Scanner entrada = new Scanner(System.in);
        System.out.println("digite seu nome: ");
        String nome = entrada.nextLine();
        System.out.println("diigte seu sobrenome: ");
        String sobrenome = entrada.nextLine();
        System.out.println("digite sua idade: ");
        int idade = entrada.nextInt();
        System.out.printf("%s %s tem %d anos", nome, sobrenome, idade);
        entrada.close();

    }
}
