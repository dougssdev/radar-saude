package br.com.prod.radarsaude.dto.usuarios;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UsuarioRequestDTO(

        @NotBlank
        String nome,
        @Email
        String email,
        @NotBlank
        String senhaHash,
        @NotBlank
        String telefone
) {
}
