package br.com.prod.radarsaude.repositories;

import br.com.prod.radarsaude.models.Convenio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConvenioRepository extends JpaRepository<Convenio, Long> {
}
