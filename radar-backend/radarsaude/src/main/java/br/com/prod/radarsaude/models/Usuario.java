package br.com.prod.radarsaude.models;

import br.com.prod.radarsaude.dto.usuarios.UsuarioRequestDTO;
import br.com.prod.radarsaude.models.enums.PapelUsuario;
import br.com.prod.radarsaude.models.enums.StatusAtivo;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Date;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table
public class Usuario implements UserDetails {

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
        this.telefone = dados.telefone();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(
                new SimpleGrantedAuthority(("ROLE_" + role.name()))
        );
    }

    @Override
    public @Nullable String getPassword() {
        return senhaHash;
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return ativo == StatusAtivo.ATIVO;
    }
}
