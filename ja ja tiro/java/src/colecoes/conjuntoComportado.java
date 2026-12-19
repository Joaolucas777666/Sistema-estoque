package colecoes;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class conjuntoComportado {
    public static void main(String[] args) {
        // Set<String> lista = new HashSet<String>();
        Set<String> lista = new TreeSet<>(); // faz ficar em ordem
        lista.add("ana");
        lista.add("carlos");
        lista.add("luca");
        lista.add("pedro");

        for (String candidato : lista) {
            System.out.println(candidato);
        }
    }

}
