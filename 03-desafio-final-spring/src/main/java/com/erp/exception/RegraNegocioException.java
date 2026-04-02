package com.erp.exception;

// Para violações de regras (E-mail duplicado, falta de estoque) 
public class RegraNegocioException extends RuntimeException {
    public RegraNegocioException(String mensagem) {
        super(mensagem);
    }
}