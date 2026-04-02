package com.erp.exception;

// Estende RuntimeException para ser capturada pelo Handler
public class TransicaoStatusInvalidaException extends RuntimeException {
    public TransicaoStatusInvalidaException(String mensagem) {
        super(mensagem);
    }
}