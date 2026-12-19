public class SwitchSemBreak {
    public static void main(String[] args) {
        String faixa = "preta";

        switch (faixa.toLowerCase()) {
            case "preta":
                System.out.println("sei alg");
            case "roxa":
                System.out.println("sei al ");

            case "marrom":
                System.out.println("sei a");

            default:
                System.out.println("sei nada");
        }
    }

}
