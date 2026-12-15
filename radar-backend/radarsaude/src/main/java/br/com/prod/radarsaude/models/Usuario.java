package br.com.prod.radarsaude.models;

import br.com.prod.radarsaude.dto.usuarios.UsuarioRequestDTO;
import br.com.prod.radarsaude.models.enums.PapelUsuario;
import br.com.prod.radarsaude.models.enums.StatusAtivo;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table
public class Usuario {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany (fetch = FetchType.LAZY)
    private List<UsuarioClinica> usuarioClinica;

    @OneToMany (fetch = FetchType.LAZY)
    private List<Favorito> favoritos;

    @OneToMany (fetch = FetchType.LAZY)
    private List<Agendamento> agendamentos;

    private String nome;
    private String email;
    private String senha;
    private String senhaHash;
    private String telefone;

    @Enumerated(EnumType.STRING)
    private StatusAtivo ativo;

    @Enumerated(EnumType.STRING)
    private PapelUsuario role;

    private LocalDateTime criadoEm;

    public Usuario(UsuarioRequestDTO dados) {
        this.nome = dados.nome();
        this.email = dados.email();
        this.senha = dados.senha();
        this.telefone = dados.telefone();
    }
}
