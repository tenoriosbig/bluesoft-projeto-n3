package com.erp.exception;

// Exceção para quando um ID não existe no banco (Retornará 404) 
public class RecursoNaoEncontradoException extends RuntimeException {
    public RecursoNaoEncontradoException(String mensagem) {
        super(mensagem); // Passa a mensagem para a classe pai
    }
}