package br.com.prod.radarsaude.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Table
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UnidadeClinica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "clinica_id")
    private Clinica clinica;

    @OneToMany
    private List<ProfissionalClinica> profissionalClinicas;

    @ManyToMany
    @JoinTable (name = "unidade_especialidade",
    joinColumns = @JoinColumn(name = "unidade_clinica_id"),
    inverseJoinColumns = @JoinColumn(name = "especialidade_id"))
    private List<Especialidade> especialidade;

    @OneToMany
    private List<UnidadeConvenio> unidadeConvenios;

    private String nomeUnidade;
    private String logradouro;
    private String numero;
    private String complemento;
    private String bairro;
    private String cidade;
    private String uf;
    private String cep;
    private String latitude;
    private String longitude;
    private String telefone;

}
