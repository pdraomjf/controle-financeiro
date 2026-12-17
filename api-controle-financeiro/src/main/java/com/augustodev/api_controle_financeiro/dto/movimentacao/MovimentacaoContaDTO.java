package com.augustodev.api_controle_financeiro.dto.movimentacao;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MovimentacaoContaDTO {

    @NotNull
    private UUID id_conta;

}
