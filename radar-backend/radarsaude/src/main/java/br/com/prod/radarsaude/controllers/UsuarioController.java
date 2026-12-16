package br.com.prod.radarsaude.controllers;

import br.com.prod.radarsaude.dto.login.LoginRequestDTO;
import br.com.prod.radarsaude.dto.login.LoginResponseDTO;
import br.com.prod.radarsaude.dto.usuarios.UsuarioRequestDTO;
import br.com.prod.radarsaude.dto.usuarios.UsuarioResponseDTO;
import br.com.prod.radarsaude.services.auth.AutenticacaoService;
import br.com.prod.radarsaude.services.usuarios.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class UsuarioController {

    @Autowired
    UsuarioService usuarioService;
    @Autowired
    private AutenticacaoService autenticacaoService;

    @PostMapping("/register")
    public ResponseEntity<UsuarioResponseDTO> cadastraUsuario(@RequestBody @Valid UsuarioRequestDTO dados){

        UsuarioResponseDTO usuario = usuarioService.cadastraUsuario(dados);

        return ResponseEntity.status(HttpStatus.CREATED).body(usuario);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login (@RequestBody @Valid LoginRequestDTO dados){
        LoginResponseDTO resposta = autenticacaoService.autenticar(dados);

        return ResponseEntity.ok(resposta);
    }
}
