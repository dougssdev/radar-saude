package br.com.prod.radarsaude.models;

import br.com.prod.radarsaude.models.enums.StatusAtivo;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table
@NoArgsConstructor
@AllArgsConstructor
public class Especialidade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToMany
    @JoinTable (name = "profissional_especialidade",
            joinColumns = @JoinColumn(name = "especialidade_id"),
            inverseJoinColumns = @JoinColumn(name = "profissional_id"))
    private List<Profissional> profissionalList;

    private String nome;
    private String descricao;

    @Enumerated(EnumType.STRING)
    private StatusAtivo ativo;
}
