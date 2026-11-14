
package br.com.pontedobem.repository;

import br.com.pontedobem.entity.TipoBeneficiario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TipoBeneficiarioRepository extends JpaRepository<TipoBeneficiario, Long> {

    boolean existsByNome(String nome);

    boolean existsByNomeAndIdNot(String nome, Long id);

    List<TipoBeneficiario> findByAtivoTrue();
}
