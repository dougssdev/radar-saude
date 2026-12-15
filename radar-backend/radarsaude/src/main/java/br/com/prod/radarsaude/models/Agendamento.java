package br.com.prod.radarsaude.models;

import br.com.prod.radarsaude.models.enums.StatusAgendamento;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.LocalTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table
public class Agendamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Usuario usuario;

    @ManyToOne
    private Profissional profissionalClinicaId;

    @OneToOne
    private Avaliacao avaliacao;

    private LocalTime inicio;
    private LocalTime fim;

    @Enumerated(EnumType.STRING)
    private StatusAgendamento status;
    private LocalDateTime criadoEm;
    private String motivoCancelamento;

}
