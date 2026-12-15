package br.com.prod.radarsaude.models;

import br.com.prod.radarsaude.models.enums.StatusAtivo;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table
public class Profissional {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany
    private List<ProfissionalClinica> profissionalClinica;

    private String nome;
    private String registroConcelho;
    private String numeroRegistro;
    private String UFRegistro;
    private String descricao;

    @Enumerated(EnumType.STRING)
    private StatusAtivo ativo;


}
