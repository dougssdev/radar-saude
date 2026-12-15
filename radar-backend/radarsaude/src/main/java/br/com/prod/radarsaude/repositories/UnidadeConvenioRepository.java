package br.com.prod.radarsaude.repositories;

import br.com.prod.radarsaude.models.UnidadeConvenio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UnidadeConvenioRepository extends JpaRepository<UnidadeConvenio, Long> {
}
