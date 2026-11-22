
package br.com.pontedobem.repository;

import br.com.pontedobem.entity.ItemDoacao;
import br.com.pontedobem.enums.StatusItemDoacao;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ItemDoacaoRepository extends JpaRepository<ItemDoacao, Long> {

    @EntityGraph(attributePaths = "doador")
    Optional<ItemDoacao> findById(Long id);

    @EntityGraph(attributePaths = "doador")
    List<ItemDoacao> findByAtivoTrue();

    @EntityGraph(attributePaths = "doador")
    List<ItemDoacao> findByStatus(StatusItemDoacao status);

    @EntityGraph(attributePaths = "doador")
    List<ItemDoacao> findByStatusAndAtivoTrue(StatusItemDoacao status);

    @EntityGraph(attributePaths = "doador")
    List<ItemDoacao> findByDoadorId(Long doadorId);

    @EntityGraph(attributePaths = "doador")
    List<ItemDoacao> findByDoadorIdAndAtivoTrue(Long doadorId);
}
