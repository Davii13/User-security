package com.example.treinamento.repository;

import org.springframework.stereotype.Repository;

@Repository
public class MensagemRepository {
     public String obterMensagem(){
          return "ola mundo teste reposyory";
     }
}
