package bkdev.estoque.service;

import bkdev.estoque.model.produto;
import bkdev.estoque.repository.produtoRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class produtoService {

    private final produtoRepository repository;

    public produtoService(produtoRepository repository) {
        this.repository = repository;
    }// parte que faz a ponte com o repository

    public produto cadastrar(produto novoProduto) {
        if (repository.existsBySku(novoProduto.getSku())) {
            throw new IllegalArgumentException("Já existe um produto com este SKU.");
        }
        return repository.save(novoProduto);
    }

    public List<produto> listarEstoqueBaixo(Integer limite) {
        return repository.findByQuantidadeLessThanEqual(limite);
    }
}

// vamos la, quando o spring chama esse construtor public
// produtoService(produtoRepository repository)ele passa pra ele o objeto criado
// apartir do repositorio e essa parte this.repository = repository; coloca esse
// objeto dentro da varival q esta la encima, essa private final
// produtoRepository repository;. e assim fica mantida ate o fim por causa do
// 'final"

// o service basicamente decide o que pode e o que não pode acontecer.