package com.example.treinamento.service;
import com.example.treinamento.exceptions.RecursoNaoEncontradoException;
import com.example.treinamento.model.*;
import org.springframework.stereotype.*;
import java.util.*;
import com.example.treinamento.repository.produtoRepository;
import com.example.treinamento.exceptions.RecursoNaoEncontradoException;
@Service
public class ProdutoService {
    private final produtoRepository produtoRepository;

    public ProdutoService(produtoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }
       
   public List<Produto> listarProdutos(){
   return produtoRepository.findAll();
   }
   public Produto buscarPorId(Long id){
    return produtoRepository.findById(id)
    .orElseThrow(()-> new RecursoNaoEncontradoException("produto com id"+id+"nao encontrado"));
   }
   public Produto salvaProduto(Produto a){
    return produtoRepository.save(a);
   }
   public void deletarProduto(long id ){
if (!produtoRepository.existsById(id)){
    throw new RecursoNaoEncontradoException("pruduto nao encontrado");
}

    produtoRepository.deleteById(id);
   }
}
