package com.example.treinamento.exceptions;

public class RecursoNaoEncontradoException extends RuntimeException {
    public RecursoNaoEncontradoException(String mensagem){
        //super serve para acessar algo da classe pai (classe base).
        super(mensagem);
    }
}
