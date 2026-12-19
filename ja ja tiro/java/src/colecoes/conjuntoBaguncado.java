package colecoes;

import java.util.HashSet;
import java.util.Set;

public class conjuntoBaguncado {
    public static void main(String[] args) {
        HashSet conjunto = new HashSet();
        conjunto.add(1.2);
        conjunto.add(true);
        conjunto.add("teste");
        conjunto.add(1);
        conjunto.add("x");

        System.out.println("tamnho é " + conjunto.size());
        System.out.println(conjunto.remove("x"));
        System.out.println(conjunto.contains(1.2));

        Set nums = new HashSet();
        nums.add(1);
        nums.add(2);
        nums.add(3);
        System.out.println(nums);

        conjunto.addAll(nums); // união entre dois conjuntos
        System.out.println(conjunto);
        conjunto.retainAll(nums);
        conjunto.clear(); // limpar o conjunto

        System.out.println(conjunto);

    }

}
