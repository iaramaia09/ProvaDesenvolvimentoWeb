package com.exemplo.manutencao.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<ErroResponse> tratarRecursoNaoEncontrado(RecursoNaoEncontradoException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErroResponse(404, ex.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResponse> tratarValidacao(MethodArgumentNotValidException ex) {
        String mensagem = "Dados inválidos.";

        if (!ex.getBindingResult().getFieldErrors().isEmpty()) {
            FieldError erro = ex.getBindingResult().getFieldErrors().get(0);
            if (erro.getDefaultMessage() != null) {
                mensagem = erro.getDefaultMessage();
            }
        }

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErroResponse(400, mensagem));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErroResponse> tratarRequisicaoInvalida(HttpMessageNotReadableException ex) {
        String mensagem = "Dados inválidos.";
        String textoCompleto = ex.getMessage();

        if (textoCompleto != null) {
            if (textoCompleto.contains("Prioridade") || textoCompleto.contains("prioridade")) {
                mensagem = "Prioridade inválida.";
            } else if (textoCompleto.contains("StatusChamado") || textoCompleto.contains("status")) {
                mensagem = "Status inválido.";
            }
        }

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErroResponse(400, mensagem));
    }
}
