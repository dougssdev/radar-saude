package br.com.prod.radarsaude.repositories;

import br.com.prod.radarsaude.models.ConfiguracaoAgenda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConfiguracaoAgendaRepository extends JpaRepository <ConfiguracaoAgenda, Long> {
}
