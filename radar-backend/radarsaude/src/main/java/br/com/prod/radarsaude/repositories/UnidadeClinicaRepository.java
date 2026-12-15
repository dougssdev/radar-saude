package br.com.prod.radarsaude.repositories;

import br.com.prod.radarsaude.models.UnidadeClinica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UnidadeClinicaRepository extends JpaRepository<UnidadeClinica, Long> {
}
