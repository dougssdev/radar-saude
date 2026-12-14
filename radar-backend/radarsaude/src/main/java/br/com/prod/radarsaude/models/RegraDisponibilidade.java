package br.com.prod.radarsaude.models;

import br.com.prod.radarsaude.models.enums.DiaSemana;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Table
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RegraDisponibilidade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn (name = "profissional_clinica_id")
    private ProfissionalClinica profissionalClinica;

    @Enumerated(EnumType.STRING)
    private DiaSemana diaSemana;

    private LocalTime horaInicio;
    private LocalTime horaFim;
    private LocalTime duracaoMinutos;

    private LocalDate dataInicioVigencia;

    @Column(nullable = true)
    private LocalDate dataFimVigencia;
}
