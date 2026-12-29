package bkdev.estoque.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// essas anotações servem para avisar ao spring que é um controller
//  e que ele deve receber requisições
// feito por buda
import org.springframework.web.bind.annotation.CrossOrigin;

import bkdev.estoque.model.produto;
import bkdev.estoque.service.produtoService;

// essa anotação serve para permitir que o front-end acesse o back-end,
//  mesmo estando em portas diferentes
// feito por buda
@CrossOrigin(origins = "http://localhost:5500")

@RestController
// avisa ao string q é um controller
@RequestMapping("/produtos")
// entao afinal @RequestMapping("/produtos") serve para guiar ao spring para
// qual controller deve mandar a requisição
public class produtoController {
    private final produtoService service;

    public produtoController(produtoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<produto> cadastrar(@RequestBody produto novoProduto) {
        // essa linha ^ serve para receber em json o pedido e trasnformar em um objeto
        // java, para que o java consiga entendere
        produto salvo = service.cadastrar(novoProduto);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    public static class BaixaEstoqueRequest {
        // basicamente o static diz que existe dentro da classe maior mas nao precisa de
        // algo dela pra existir
        private int quantidade;

        public int getQuantidade() {
            return quantidade;
        }

        public void setQuantidade(int quantidade) {
            this.quantidade = quantidade;
        }

    }

    @PostMapping("/{sku}/baixa")
    public ResponseEntity<produto> darBaixa(
            @PathVariable String sku,
            @RequestBody BaixaEstoqueRequest request) {

        produto atualizado = service.darBaixaPorSku(sku, request.getQuantidade());
        return ResponseEntity.ok(atualizado);
    }

}
