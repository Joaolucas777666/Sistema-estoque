package bkdev.estoque.service;

import bkdev.estoque.model.produto;
import bkdev.estoque.repository.produtoRepository;
import jakarta.transaction.Transactional;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class produtoService {

    private final produtoRepository repository;

    public produtoService(produtoRepository repository) {
        this.repository = repository;
    }

    public produto cadastrar(produto novoProduto) {
        if (repository.existsBySku(novoProduto.getSku())) {
            throw new IllegalArgumentException("Já existe um produto com este SKU.");
        }
        if (novoProduto.getQuantidade() < 0) {
            throw new IllegalArgumentException("Quantidade inicial não pode ser negativa.");
        }
        return repository.save(novoProduto);
    }

    @Transactional
    public produto darBaixaPorSku(String sku, int quantidadeVendida) {
        if (quantidadeVendida <= 0) {
            throw new IllegalArgumentException("Quantidade de baixa deve ser maior que zero.");
        }

        produto item = repository.findBySku(sku)
                .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado para o SKU: " + sku));

        int novoSaldo = item.getQuantidade() - quantidadeVendida;
        if (novoSaldo < 0) {
            throw new IllegalStateException("Estoque insuficiente para o SKU: " + sku);
        }

        item.setQuantidade(novoSaldo);
        return repository.save(item);
    }
}

// vamos la, quando o spring chama esse construtor public
// produtoService(produtoRepository repository)ele passa pra ele o objeto criado
// apartir do repositorio e essa parte this.repository = repository; coloca esse
// objeto dentro da varival q esta la encima, essa private final
// produtoRepository repository;. e assim fica mantida ate o fim por causa do
// 'final"

// o service basicamente decide o que pode e o que não pode acontecer.