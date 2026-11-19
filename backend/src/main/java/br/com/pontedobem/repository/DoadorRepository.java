package br.com.pontedobem.repository;

import br.com.pontedobem.entity.Doador;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DoadorRepository extends JpaRepository<Doador, Long>{

    List<Doador> findByAtivoTrue();
}
