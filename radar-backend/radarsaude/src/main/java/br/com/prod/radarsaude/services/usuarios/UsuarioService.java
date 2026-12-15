package br.com.prod.radarsaude.services.usuarios;

import br.com.prod.radarsaude.config.SecurityConfig;
import br.com.prod.radarsaude.dto.usuarios.UsuarioRequestDTO;
import br.com.prod.radarsaude.dto.usuarios.UsuarioResponseDTO;
import br.com.prod.radarsaude.models.Usuario;
import br.com.prod.radarsaude.models.enums.PapelUsuario;
import br.com.prod.radarsaude.models.enums.StatusAtivo;
import br.com.prod.radarsaude.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UsuarioService {

    @Autowired
    UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public UsuarioResponseDTO cadastraUsuario (UsuarioRequestDTO dados){
        Usuario user = new Usuario(dados);
        user.setRole(PapelUsuario.PACIENTE);
        user.setAtivo(StatusAtivo.ATIVO);
        user.setCriadoEm(LocalDateTime.now());

        String senhaHash = passwordEncoder.encode(dados.senha());
        user.setSenhaHash(senhaHash);

        if(usuarioRepository.existsByEmail(dados.email())){
            throw new IllegalArgumentException("E-mail já cadastrado");
        }

        Usuario usuario = usuarioRepository.save(user);

        return new UsuarioResponseDTO(usuario);
    }

}
