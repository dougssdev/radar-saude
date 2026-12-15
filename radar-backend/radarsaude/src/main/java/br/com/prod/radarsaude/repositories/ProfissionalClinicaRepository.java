package br.com.prod.radarsaude.repositories;

import br.com.prod.radarsaude.models.ProfissionalClinica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfissionalClinicaRepository extends JpaRepository<ProfissionalClinica, Long> {
}
