package fundamentos;

public class temperatura {
    public static void main(String[] args) {
        final double FATOR = 5.0 / 9.0;
        final double DIFERENCA = 32;
        double fah = 86;
        double cel = (fah - DIFERENCA) * FATOR;
        System.out.println(cel);
    }
}
