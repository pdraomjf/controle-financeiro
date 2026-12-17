package com.augustodev.api_controle_financeiro.dto.conta;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ContaSaldoDTO {
    @NotNull
    private UUID id;
}
