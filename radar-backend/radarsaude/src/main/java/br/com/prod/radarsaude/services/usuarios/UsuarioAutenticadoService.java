package br.com.prod.radarsaude.services.usuarios;

import br.com.prod.radarsaude.models.Usuario;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioAutenticadoService {

    public Usuario getUsuarioAutenticado(){
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

       if (authentication == null || !authentication.isAuthenticated() ||
               !(authentication.getPrincipal() instanceof Usuario usuario)){
           throw new IllegalStateException("Usuário não autenticado.");
       }
       return usuario;
    }
}
