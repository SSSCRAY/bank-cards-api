package com.example.bankcards.dto;

import java.math.BigDecimal;

public record TransferRequestDTO(
        Long fromCardId,
        Long toCardId,
        BigDecimal amount
) {}
