package com.example.treinamento.service;

import org.springframework.stereotype.Service;

import com.example.treinamento.repository.MensagemRepository;

@Service
public class MensagemService {
    private final MensagemRepository mensagemRepository;
    public MensagemService(MensagemRepository mensagemRepository){
        this.mensagemRepository=mensagemRepository;
    }
   public String obterMensagem(){
    return mensagemRepository.obterMensagem();
   }
}
