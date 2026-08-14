package com.example.cadastrocliente.dto;

import java.time.LocalDateTime;

public record ClienteDto(
         String nome,
         String email,
         String cpf,
         LocalDateTime dataNascimento
) {

}
