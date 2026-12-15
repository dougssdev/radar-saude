package br.com.prod.radarsaude.models;

import br.com.prod.radarsaude.models.enums.StatusAtivo;
import br.com.prod.radarsaude.models.enums.StatusCadastro;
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
public class Clinica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "clinica", fetch = FetchType.LAZY)
    private List<UnidadeClinica> unidades;

    @OneToMany (fetch = FetchType.LAZY)
    private List<Favorito> favoritos;

    private String nome;
    private String cnpj;
    private String descricao;
    private String emailContato;
    private String telefone;

    @Enumerated(EnumType.STRING)
    private StatusCadastro statusCadastro;

    @Enumerated(EnumType.STRING)
    private StatusAtivo statusAtivo;
}
