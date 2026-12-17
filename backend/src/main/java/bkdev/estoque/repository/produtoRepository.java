package bkdev.estoque.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import bkdev.estoque.model.produto;

public interface produtoRepository extends JpaRepository<produto, Long> {
    Optional<produto> findBySku(String sku);

    boolean existsBySku(String sku);

    List<produto> findByQuantidadeLessThanEqual(Integer quantidade);

    List<produto> findByNomeContainingIgnoreCase(String nome);
}
