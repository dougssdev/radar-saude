package br.com.prod.radarsaude.models;

import br.com.prod.radarsaude.models.enums.PapelClinica;
import br.com.prod.radarsaude.models.enums.StatusAtivo;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UsuarioClinica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="usuario_id")
    private Usuario usuarioId;

    @ManyToOne
    @JoinColumn(name="clinica_id")
    private Clinica clinicaId;

    private String cargoClinica;

    @Enumerated(EnumType.STRING)
    private StatusAtivo statusAtivo;

    @Enumerated(EnumType.STRING)
    private PapelClinica papelClinica;

}
