package com.example.treinamento.controller;
import com.example.treinamento.service.ProdutoService;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.*;

import com.example.treinamento.exceptions.RecursoNaoEncontradoException;
import com.example.treinamento.model.Produto;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {
    private final ProdutoService ProdutoService;

    public ProdutoController(com.example.treinamento.service.ProdutoService produtoService) {
        ProdutoService = produtoService;
    }
    @GetMapping
    public List<Produto> ListarProdutos() {
        return ProdutoService.listarProdutos();
    }
    
@GetMapping("/{id}")
public Produto buscarProduto(@PathVariable Long id) {
                  return ProdutoService.buscarPorId(id);
}

    @PostMapping
    public Produto criarProduto(@RequestBody Produto produto) {
    
        
        return ProdutoService.salvaProduto(produto);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable Long id){
        ProdutoService.deletarProduto(id);
        return ResponseEntity.noContent().build();
    }
}
