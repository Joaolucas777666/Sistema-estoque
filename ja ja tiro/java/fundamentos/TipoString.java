package fundamentos;

public class TipoString {
    public static void main(String[] args) {
        System.out.println("ola pessoal".charAt(2));
        String s = "Boa tarde";
        System.out.println(s.concat("!!!"));
        System.out.println(s + "!!!");
        System.out.println(s.startsWith("boa"));
        System.out.println(s.toLowerCase().startsWith("boa"));
        System.out.println(s.length());
        System.out.println(s.equals("boa tarde"));
        System.out.println(s.equalsIgnoreCase("boa tarde"));

        var nome = "pedro";
        var sobrenome = "santos";
        var idade = 33;
        var salario = 12345.987;

        System.out.println("nome:" + nome + "\nsobrenome:"
                + sobrenome + "\nidade" + idade + "\nsalario:" + salario + "\n\n");

        System.out.printf("o senhor %s %s tem %d anos e ganha R$%.2f.", nome,
                sobrenome, idade, salario);

        String frase = String.format("\no senhor %s %s tem %d anos e ganha R$%.2f.", nome, sobrenome, idade, salario);
        System.out.println(frase);

        System.out.println("frase qualquer".contains("qual"));
        System.out.println("frase qualquer".indexOf("qual"));
        System.out.println("frase qualquer".substring(6));
        System.out.println("frase qualquer".substring(6, 10));

        var nomme = "kayo";
        var idadee = 22;

        String frasedois = String.format("meu nome é %s e tenho %s anos", nomme, idadee);
        System.out.println(frasedois);

        System.out.println("meu nome é " + nomme + " e tenho " + idadee + " anos");

        var frasetres = "meu nome é " + nomme + " e tenho " + idadee + " anos";

        System.out.println(frasetres);

    }
}
