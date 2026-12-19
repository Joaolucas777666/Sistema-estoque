package Array;

import java.util.Scanner;

public class exercicio2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("quantos alunos? ");
        int qtdealunos = entrada.nextInt();

        System.out.print("quantas notas por aluno? ");
        int qtdenotas = entrada.nextInt();

        double[][] notasdaturma = new double[qtdealunos][qtdenotas];

        double total = 0;
        for (int a = 0; a < notasdaturma.length; a++) {
            for (int n = 0; n < notasdaturma[a].length; n++) {
                System.out.printf("informe a nota do %d do aluno %d: ", n, a);
                notasdaturma[a][n] = entrada.nextDouble();
                total += notasdaturma[a][n];
            }
        }
        double media = total / (qtdealunos * qtdenotas);
        System.out.println("media da turma é " + media);
        entrada.close();
    }

}
