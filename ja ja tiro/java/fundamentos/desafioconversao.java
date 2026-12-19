package fundamentos;

import java.util.Scanner;

public class desafioconversao {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("\ninforme o primeiro salario: ");
        String valor1 = entrada.nextLine().replace(",", ".");

        System.out.print("\ninforme o segundo salario: ");
        String valor2 = entrada.nextLine().replace(",", ".");

        System.out.print("\ninforme o terceiro salario: ");
        String valor3 = entrada.nextLine().replace(",", ".");

        double salario1 = Double.parseDouble(valor1);
        double salario2 = Double.parseDouble(valor2);
        double salario3 = Double.parseDouble(valor2);

        double media = (salario1 + salario2 + salario3) / 3;

        System.out.println("a media dos salarios é " + media);

        entrada.close();

    }
}
