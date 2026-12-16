package br.com.prod.radarsaude.services.auth;

import br.com.prod.radarsaude.dto.login.LoginRequestDTO;
import br.com.prod.radarsaude.dto.login.LoginResponseDTO;
import br.com.prod.radarsaude.models.Usuario;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class AutenticacaoService {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;


    public AutenticacaoService(AuthenticationManager authenticationManager, TokenService tokenService) {
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
    }

    public LoginResponseDTO autenticar(LoginRequestDTO dados){

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dados.email(),
                        dados.senha())
        );

        Usuario usuario = (Usuario) authentication.getPrincipal();

        String token = tokenService.gerarToken(usuario);

        return new LoginResponseDTO(token);
    }
}
