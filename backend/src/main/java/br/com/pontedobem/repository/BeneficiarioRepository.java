package br.com.pontedobem.repository;

import br.com.pontedobem.entity.Beneficiario;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BeneficiarioRepository extends JpaRepository<Beneficiario, Long> {

    @EntityGraph(attributePaths = "tipoBeneficiario")
    Optional<Beneficiario> findById(Long id);

    @EntityGraph(attributePaths = "tipoBeneficiario")
    Optional<Beneficiario> findWithTipoBeneficiarioById(Long id);

    @EntityGraph(attributePaths = "tipoBeneficiario")
    List<Beneficiario> findByAtivoTrue();
}