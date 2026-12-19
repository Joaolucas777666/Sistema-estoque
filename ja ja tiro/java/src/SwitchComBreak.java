import java.util.Scanner;

public class SwitchComBreak {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String conceito = "";

        System.out.print("digite sua nota: ");
        int nota = entrada.nextInt();
        switch (nota) {
            case 10:
                conceito = "A";
                break;
            case 9:
                conceito = "B";
                break;
            case 8:
                conceito = "C";
                break;
            case 7:
                conceito = "D";
                break;

            default:
                conceito = "conceito nao informado";
                break;

        }
        System.err.println("conceito é " + conceito);
        entrada.close();
    }

}
