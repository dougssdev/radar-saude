package br.com.prod.radarsaude.models;

import br.com.prod.radarsaude.models.enums.StatusAtivo;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.swing.*;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Entity
@Table
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ProfissionalClinica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "profissional_id")
    private Profissional profissionalId;

    @ManyToOne
    @JoinColumn(name = "unidade_id")
    private UnidadeClinica unidadeId;

    @OneToMany
    private List<RegraDisponibilidade> regraDisponibilidade;

    @OneToMany
    private List<BloqueioAgenda> bloqueioAgenda;

    @ManyToOne
    @JoinColumn(name = "agendamento_id")
    private Agendamento agendamento;

    @Enumerated(EnumType.STRING)
    private StatusAtivo ativa;

    private LocalDate dataInicio;

}
