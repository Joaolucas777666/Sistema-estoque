package bkdev.estoque.model;

import java.math.BigDecimal;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

// feito por buda: faltava este import. @NotNull e a anotacao
// de campo obrigatorio para numero; @NotBlank, que ja estava
// aqui, so serve para texto.
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

@Entity
@Table(name = "produtos")
public class produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O codigo SKU é obrigatorio")
    @Column(nullable = false, unique = true, length = 50)
    private String sku;

    @NotBlank(message = "O nome do produto é obrigatorio")
    @Column(nullable = false, length = 50)
    private String nome;

    @NotBlank(message = "A descrição é obrigatoria")
    @Column(nullable = false, length = 150)
    private String descricao;
    
    // feito por buda: aqui estava @NotBlank, e esse foi o erro.
    // @NotBlank verifica se um TEXTO nao esta vazio, mas preco
    // e BigDecimal, um numero. O validador nao sabe aplicar
    // "nao-branco" em numero e quebrava o cadastro inteiro com
    // UnexpectedTypeException. Para numero, o certo e @NotNull,
    // que so exige que o campo venha preenchido.
    @NotNull(message = "O preço é obrigatorio")
    @PositiveOrZero(message = "O preço nao pode ser negativo")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal preco;

    // feito por buda: mesmo caso do preco, quantidade e numero
    // (Integer), @NotBlank nao serve, trocado por @NotNull.
    @NotNull(message = "a quantidade deve ser obrigatoria")
    @Min(value = 0, message = "Coloque um valor valido")
    @Column(nullable = false)
    private Integer quantidade;

    public produto() {

    }

    public produto(String sku, String nome, String descricao, BigDecimal preco, Integer quantidade) {
        this.sku = sku;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.quantidade = quantidade;

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

}

// basicamente quando peco o id o
// spring pega o construtor vazio, com ele cria um espaço na memoria vazio e vai
// pegando do banco de
// dados os atributos e vai criando um objeto e depois q cria me entrega oq pedi