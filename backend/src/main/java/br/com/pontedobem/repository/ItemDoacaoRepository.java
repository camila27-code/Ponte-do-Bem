
package br.com.pontedobem.repository;

import br.com.pontedobem.entity.ItemDoacao;
import br.com.pontedobem.enums.StatusItemDoacao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemDoacaoRepository extends JpaRepository<ItemDoacao, Long> {

    List<ItemDoacao> findByStatus(StatusItemDoacao status);

    List<ItemDoacao> findByDoadorId(Long doadorId);
}
