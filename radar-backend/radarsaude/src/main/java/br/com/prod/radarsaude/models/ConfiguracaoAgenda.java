package br.com.prod.radarsaude.models;

import br.com.prod.radarsaude.models.enums.AntecedenciaCancelamento;
import br.com.prod.radarsaude.models.enums.ModoConfirmacao;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ConfiguracaoAgenda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long unidadeId;

    private ModoConfirmacao confirmacao;

    @Enumerated(EnumType.STRING)
    private AntecedenciaCancelamento antecedenciaCancelamento;

    private int intervaloAgendamento;
}
