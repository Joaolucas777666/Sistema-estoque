package src;

import javax.swing.JOptionPane;

public class ifelse {
    public static void main(String[] args) {
        String valor = JOptionPane.showInputDialog("Infome o numero: ");
        int numero = Integer.parseInt(valor);

        if (numero % 2 == 0) {
            System.out.println("numero par");

        } else {
            System.out.println("numero é impar");
        }
    }

}
