package classe;

public class produto2 {
    String nome;
    double preco;
    static double desconto = 0.25;

    produto2() {

    }

    produto2(String nomeinicial, double precoinicial) {
        nome = nomeinicial;
        preco = precoinicial;

    }

    double precocomdesconto() {
        return preco * (1 - desconto);
    }

    double precocomdesconto(double descontodogerente) {
        return preco * (1 - desconto + descontodogerente);
    }
}
