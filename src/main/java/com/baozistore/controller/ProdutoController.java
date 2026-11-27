package com.baozistore.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.baozistore.model.Produto;
import com.baozistore.repository.ProdutoRepository;
import com.baozistore.repository.PedidoRepository;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoRepository produtoRepository;
    private final PedidoRepository pedidoRepository;

    // Construtor
    public ProdutoController(ProdutoRepository produtoRepository,
                             PedidoRepository pedidoRepository) {

        this.produtoRepository = produtoRepository;
        this.pedidoRepository = pedidoRepository;
    }

    // Cadastrar produto
    @PostMapping
    public ResponseEntity<Produto> cadastrar(@RequestBody Produto produto) {

        produto.setId(null);

        Produto produtoSalvo = produtoRepository.save(produto);

        return ResponseEntity.status(HttpStatus.CREATED).body(produtoSalvo);
    }

    // Listar todos os produtos
    @GetMapping
    public List<Produto> listar() {

        return produtoRepository.findAll();
    }

    // Buscar produto por ID
    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarPorId(@PathVariable Long id) {

        return produtoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Excluir produto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        // Verificar se o produto existe
        if (!produtoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        // Verificar se o produto possui pedidos
        if (pedidoRepository.existsByProdutoId(id)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        produtoRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}