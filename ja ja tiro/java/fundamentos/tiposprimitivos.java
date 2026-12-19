package fundamentos;

public class tiposprimitivos {
    public static void main(String[] args) {
        // tipos numericos inteiros
        byte anosdeempresa = 23;
        short numerodevooos = 542;
        int id = 56789;
        long pontosacumulados = 3_234_845_223L;
        // tipos numericos reais
        float salario = 11_445.44F;
        double vendasacumuladas = 2_991_797_103.01;
        // tipo boolean
        boolean estardeferias = false;
        // tipo caractere
        char status = 'A'; // ativo

        // dias de empresa
        System.out.println(anosdeempresa * 365);

        // numero de viagens
        System.out.println(numerodevooos / 2);
        // pontos por real
        System.out.println(pontosacumulados / vendasacumuladas);
        System.out.println(id + ":ganha -> " + salario);
        System.out.println("ferias? " + estardeferias);
        System.out.println("satus " + status);
    }
}
