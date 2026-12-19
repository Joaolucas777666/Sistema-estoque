package fundamentos;

public class notacaoponto {
    public static void main(String[] args) {
        String s = "bom dia x";
        s = s.replace("x", "senhora");
        s = s.toUpperCase();
        s = s.concat("!!!");
        System.out.println(s);

        String x = "Leo".toUpperCase();
        System.out.println(x);

        String y = "bom dia x".replace("x", "gui").toUpperCase().concat("!!!");
        System.out.println(y);
        // tipo primitivo nao tem o opérador "."
        int a = 3;
        System.out.println(a);
    }
}
