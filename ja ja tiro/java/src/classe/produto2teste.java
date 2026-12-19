package classe;

public class produto2teste {
    public static void main(String[] args) {
        produto2 p1 = new produto2();
        p1.nome = "notbook";
        p1.preco = 5000;

        produto2 p2 = new produto2("televisao", 4000);

        produto2.desconto = 0.50;

        System.out.println(p1.precocomdesconto());
        System.out.println(p2.precocomdesconto());
        System.out.println(p1.precocomdesconto(5));
    }

}
