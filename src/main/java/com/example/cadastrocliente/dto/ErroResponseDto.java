package com.example.cadastrocliente.dto;

import java.time.LocalDateTime;

public record ErroResponseDto(
        LocalDateTime time,
        int status,
        String erro,
        String mensagem
) {
}
