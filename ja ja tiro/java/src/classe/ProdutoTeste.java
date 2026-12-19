package classe;

public class ProdutoTeste {
    public static void main(String[] args) {
        Produto p1 = new Produto();
        p1.nome = "celular";
        p1.preco = 2000.00;
        p1.desconto = 0.25;

        var p2 = new Produto();
        p2.nome = "caneta";
        p2.preco = 15.00;
        p2.desconto = 0.25;

        System.out.println(p1.nome);
        System.out.println(p2.nome);

        Double precoFinal1 = p1.precoComDesconto(0.1);
        Double precoFinal2 = p2.precoComDesconto(0.1);
        Double mediaCarrinho = (precoFinal1 + precoFinal2) / 2;

        System.out.println(mediaCarrinho);
    }

}
