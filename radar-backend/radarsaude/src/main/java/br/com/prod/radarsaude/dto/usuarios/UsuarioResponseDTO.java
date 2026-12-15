package br.com.prod.radarsaude.dto.usuarios;

import br.com.prod.radarsaude.models.Usuario;
import br.com.prod.radarsaude.models.enums.PapelUsuario;
import br.com.prod.radarsaude.models.enums.StatusAtivo;
import br.com.prod.radarsaude.models.enums.StatusCadastro;

import java.time.LocalDateTime;

public record UsuarioResponseDTO(

        Long id,
        String nome,
        String email,
        String telefone,
        PapelUsuario papelUsuario,
        StatusAtivo statusAtivo,
        LocalDateTime criadoEm

) {

    public UsuarioResponseDTO(Usuario usuario) {
        this(usuario.getId(), usuario.getNome(), usuario.getEmail(), usuario.getTelefone(),
                usuario.getRole(), usuario.getAtivo(), usuario.getCriadoEm());
    }

}
