package br.com.depaula.saude.api.repository;

import br.com.depaula.saude.api.model.Sono;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SonoRepository extends JpaRepository<Sono, Long> {
}
