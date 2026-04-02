package com.erp.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 1. Trata RecursoNaoEncontradoException -> 404 Not Found
    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<Object> handleNotFound(RecursoNaoEncontradoException ex) {
        return buildErrorResponse(HttpStatus.NOT_FOUND, "Recurso não encontrado", ex.getMessage());
    }

    // 2. Trata RegraNegocioException -> 422 Unprocessable Entity (E-mail duplicado, Falta de estoque)
    @ExceptionHandler(RegraNegocioException.class)
    public ResponseEntity<Object> handleRegraNegocio(RegraNegocioException ex) {
        return buildErrorResponse(HttpStatus.UNPROCESSABLE_ENTITY, "Erro de regra de negócio", ex.getMessage());
    }

    // 3. NOVO: Trata TransicaoStatusInvalidaException -> 409 Conflict (Matriz de status violada)
    @ExceptionHandler(TransicaoStatusInvalidaException.class)
    public ResponseEntity<Object> handleTransicaoInvalida(TransicaoStatusInvalidaException ex) {
        return buildErrorResponse(HttpStatus.CONFLICT, "Conflito na transição de status", ex.getMessage());
    }

    // 4. Trata erros de validação (@Valid) -> 400 Bad Request
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> erros = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(erro -> {
            String nomeCampo = ((FieldError) erro).getField();
            String mensagem = erro.getDefaultMessage();
            erros.put(nomeCampo, mensagem);
        });

        Map<String, Object> corpo = new LinkedHashMap<>();
        corpo.put("timestamp", LocalDateTime.now());
        corpo.put("status", HttpStatus.BAD_REQUEST.value());
        corpo.put("erro", "Erro de validação nos campos");
        corpo.put("detalhes", erros);

        return ResponseEntity.badRequest().body(corpo);
    }

    // Método auxiliar para manter o padrão das respostas de erro
    private ResponseEntity<Object> buildErrorResponse(HttpStatus status, String erro, String mensagem) {
        Map<String, Object> corpo = new LinkedHashMap<>();
        corpo.put("timestamp", LocalDateTime.now());
        corpo.put("status", status.value());
        corpo.put("erro", erro);
        corpo.put("mensagem", mensagem);
        return ResponseEntity.status(status).body(corpo);
    }
}