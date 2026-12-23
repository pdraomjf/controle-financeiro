package com.augustodev.api_controle_financeiro.dto.usuario;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class UsuarioPostPutDTO {

    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 3)
    @Pattern(regexp = "^[A-Za-zÀ-ÿ\\s]+$", message = "O nome deve conter apenas letras")
    @Schema(description = "Nome completo", example = "Nome")
    private String nome;

    @Email(message = "Email inválido.")
    @Schema(description = "E-mail do usuário", example = "exemplo@email.com")
    private String email;

    @Size(min = 6)
    @Schema(description = "Senha de acesso", example = "******", format = "password")
    private String senha;

}
