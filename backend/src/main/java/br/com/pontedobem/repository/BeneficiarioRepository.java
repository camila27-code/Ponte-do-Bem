package br.com.pontedobem.repository;

import br.com.pontedobem.entity.Beneficiario;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface BeneficiarioRepository extends JpaRepository<Beneficiario, Long> {

    @EntityGraph(attributePaths = "tipoBeneficiario")
    Optional<Beneficiario> findById(Long id);

    @EntityGraph(attributePaths = "tipoBeneficiario")
    Optional<Beneficiario> findWithTipoBeneficiarioById(Long id);

    @EntityGraph(attributePaths = "tipoBeneficiario")
    List<Beneficiario> findByAtivoTrue();

    @Query("select b from Beneficiario b join b.usuario u where u.email = :email")
    Optional<Beneficiario> findByUsuarioEmail(@Param("email") String email);
}
