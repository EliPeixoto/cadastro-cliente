package com.example.cadastrocliente.exception;

import com.example.cadastrocliente.dto.ErroResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ClienteException.class)
    public ResponseEntity<ErroResponseDto> handleClienteNotFound(ClienteException ex) {
        ErroResponseDto erro = new ErroResponseDto(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                "Cliente não encontrado",
                ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro);
    }

    // pega qualquer exception não tratada, pra não vazar stacktrace pro cliente
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroResponseDto> handleGeneric(Exception ex) {
        ErroResponseDto erro = new ErroResponseDto(
                LocalDateTime.now(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Erro interno",
                "Ocorreu um erro inesperado. Tente novamente mais tarde."
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erro);
    }
}
