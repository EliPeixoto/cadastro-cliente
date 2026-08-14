package com.example.cadastrocliente.exception;

import org.springframework.http.HttpStatus;

public class ClienteException extends RuntimeException {

    private final HttpStatus status;

    private ClienteException(String mensagem, HttpStatus status) {
        super(mensagem);
        this.status = status;
    }

    public static ClienteException naoEncontrado(Long id) {
        return new ClienteException(
                "Cliente não encontrado com id: " + id,
                HttpStatus.NOT_FOUND
        );
    }

    public static ClienteException jaExiste(String cpf) {
        return new ClienteException(
                "Já existe um cliente cadastrado com o CPF: " + cpf,
                HttpStatus.CONFLICT
        );
    }

    public HttpStatus getStatus() {
        return status;
    }
}
