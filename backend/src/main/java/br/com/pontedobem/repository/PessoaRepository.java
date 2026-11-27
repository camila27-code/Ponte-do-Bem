package br.com.pontedobem.repository;

import br.com.pontedobem.entity.Pessoa;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PessoaRepository extends JpaRepository<Pessoa, Long>{

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, Long id);

    Optional<Pessoa> findByEmail(String email);
}
