package br.com.prod.radarsaude.models;

import br.com.prod.radarsaude.models.enums.StatusAtivo;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Convenio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany
    private List<UnidadeConvenio> unidadeConvenios;

    private String nome;
    private String operadora;

    @Enumerated(EnumType.STRING)
    private StatusAtivo ativo;


}
