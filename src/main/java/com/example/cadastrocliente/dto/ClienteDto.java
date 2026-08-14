package com.example.cadastrocliente.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;

public record ClienteDto(
         String nome,
         String email,
         String cpf,
         @JsonFormat(pattern = "dd/MM/yyyy")
         LocalDate dataNascimento
) {

}
