package br.com.prod.radarsaude.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Favorito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn (name = "usuario_id")
    private Usuario usuarioId;

    @ManyToOne
    @JoinColumn (name = "clinica_id")
    private Clinica clinicaId;

    private LocalDateTime criadoEm;
}
