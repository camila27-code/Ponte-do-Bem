package br.com.pontedobem.repository;

import br.com.pontedobem.entity.Solicitacao;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SolicitacaoRepository extends JpaRepository<Solicitacao, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select s from Solicitacao s where s.id = :id")
    java.util.Optional<Solicitacao> findByIdForUpdate(@Param("id") Long id);

    @EntityGraph(attributePaths = {"beneficiario", "item"})
    List<Solicitacao> findAllByOrderByIdDesc();

    @EntityGraph(attributePaths = {"beneficiario", "item"})
    @Query("select s from Solicitacao s join s.beneficiario b join b.usuario u "
            + "where u.email = :email order by s.id desc")
    List<Solicitacao> findByBeneficiarioUsuarioEmailOrderByIdDesc(
            @Param("email") String email
    );
}
