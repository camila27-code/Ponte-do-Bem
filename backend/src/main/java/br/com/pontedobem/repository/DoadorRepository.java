package br.com.pontedobem.repository;

import br.com.pontedobem.entity.Doador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface DoadorRepository extends JpaRepository<Doador, Long>{

    List<Doador> findByAtivoTrue();

    @Query("select d from Doador d join d.usuario u where u.email = :email")
    Optional<Doador> findByUsuarioEmail(@Param("email") String email);
}
