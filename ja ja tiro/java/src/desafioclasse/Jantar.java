package desafioclasse;

public class Jantar {
    public static void main(String[] args) {
        Comida c1 = new Comida("carne", 0.300);
        Comida c2 = new Comida("arroz", 0.223);

        Pessoa p1 = new Pessoa("kayo", 75.0);
        System.out.println(p1.apresentar());
        ;
        p1.comer(c1);
        System.out.println(p1.apresentar());

        p1.comer(c2);
        System.out.println(p1.apresentar());
    }

}
