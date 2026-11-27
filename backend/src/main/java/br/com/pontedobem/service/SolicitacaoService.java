package br.com.pontedobem.service;

import br.com.pontedobem.dto.solicitacao.SolicitacaoCadastroDTO;
import br.com.pontedobem.dto.solicitacao.SolicitacaoRespostaDTO;
import br.com.pontedobem.dto.solicitacao.SolicitacaoRecusaDTO;
import br.com.pontedobem.entity.Beneficiario;
import br.com.pontedobem.entity.ItemDoacao;
import br.com.pontedobem.entity.Solicitacao;
import br.com.pontedobem.enums.StatusItemDoacao;
import br.com.pontedobem.enums.StatusSolicitação;
import br.com.pontedobem.exception.RecursoNaoEncontradoException;
import br.com.pontedobem.exception.RegraNegocioException;
import br.com.pontedobem.exception.SolicitacaoJaDecididaException;
import br.com.pontedobem.repository.BeneficiarioRepository;
import br.com.pontedobem.repository.ItemDoacaoRepository;
import br.com.pontedobem.repository.SolicitacaoRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SolicitacaoService {

    private final SolicitacaoRepository solicitacaoRepository;
    private final BeneficiarioRepository beneficiarioRepository;
    private final ItemDoacaoRepository itemDoacaoRepository;

    public SolicitacaoService(
            SolicitacaoRepository solicitacaoRepository,
            BeneficiarioRepository beneficiarioRepository,
            ItemDoacaoRepository itemDoacaoRepository
    ) {
        this.solicitacaoRepository = solicitacaoRepository;
        this.beneficiarioRepository = beneficiarioRepository;
        this.itemDoacaoRepository = itemDoacaoRepository;
    }

    @Transactional
    public SolicitacaoRespostaDTO cadastrar(
            SolicitacaoCadastroDTO dto,
            Authentication authentication
    ) {
        boolean administrador = isAdmin(authentication);
        Beneficiario beneficiario;

        if (administrador) {
            if (dto.getBeneficiarioId() == null) {
                throw new RegraNegocioException(
                        "O ADMIN deve selecionar o beneficiário da solicitação."
                );
            }
            beneficiario = beneficiarioRepository.findById(dto.getBeneficiarioId())
                    .orElseThrow(() -> new RecursoNaoEncontradoException(
                            "Beneficiário não encontrado. ID: " + dto.getBeneficiarioId()
                    ));
            if (!beneficiario.isAtivo()) {
                throw new RegraNegocioException(
                        "Não é possível solicitar itens para um beneficiário inativo."
                );
            }
        } else {
            if (dto.getBeneficiarioId() != null) {
                throw new AccessDeniedException(
                        "O beneficiário autenticado não pode informar outro beneficiário."
                );
            }
            beneficiario = beneficiarioRepository.findByUsuarioEmail(authentication.getName())
                    .orElseThrow(() -> new RecursoNaoEncontradoException(
                            "Não há um beneficiário ativo vinculado à conta autenticada."
                    ));
            if (!beneficiario.isAtivo()) {
                throw new RegraNegocioException(
                        "O cadastro de beneficiário está inativo."
                );
            }
        }

        ItemDoacao item = itemDoacaoRepository.findById(dto.getItemId())
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Item de doação não encontrado. ID: " + dto.getItemId()
                ));

        if (!item.isAtivo() || item.getStatus() != StatusItemDoacao.DISPONIVEL) {
            throw new RegraNegocioException(
                    "O item selecionado não está disponível para solicitação."
            );
        }
        if (dto.getQuantidadeSolicitada() > item.getQuantidade()) {
            throw new RegraNegocioException(
                    "A quantidade solicitada não pode exceder a quantidade disponível."
            );
        }

        Solicitacao solicitacao = new Solicitacao(
                beneficiario,
                item,
                dto.getQuantidadeSolicitada(),
                dto.getJustificativa().trim()
        );
        return new SolicitacaoRespostaDTO(solicitacaoRepository.save(solicitacao));
    }

    @Transactional(readOnly = true)
    public List<SolicitacaoRespostaDTO> listar(Authentication authentication) {
        List<Solicitacao> solicitacoes = isAdmin(authentication)
                ? solicitacaoRepository.findAllByOrderByIdDesc()
                : solicitacaoRepository.findByBeneficiarioUsuarioEmailOrderByIdDesc(
                        authentication.getName()
                );
        return solicitacoes.stream().map(SolicitacaoRespostaDTO::new).toList();
    }

    @Transactional
    public SolicitacaoRespostaDTO aprovar(Long id) {
        Solicitacao solicitacao = buscarPendenteParaDecisao(id);
        solicitacao.aprovar();
        return new SolicitacaoRespostaDTO(solicitacaoRepository.save(solicitacao));
    }

    @Transactional
    public SolicitacaoRespostaDTO recusar(Long id, SolicitacaoRecusaDTO dto) {
        Solicitacao solicitacao = buscarPendenteParaDecisao(id);
        String motivo = dto == null || dto.getMotivoRecusa() == null
                ? null
                : dto.getMotivoRecusa().trim();
        solicitacao.recusar(motivo == null || motivo.isEmpty() ? null : motivo);
        return new SolicitacaoRespostaDTO(solicitacaoRepository.save(solicitacao));
    }

    private Solicitacao buscarPendenteParaDecisao(Long id) {
        Solicitacao solicitacao = solicitacaoRepository.findByIdForUpdate(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Solicitação não encontrada. ID: " + id
                ));
        if (solicitacao.getStatus() != StatusSolicitação.PENDENTE) {
            throw new SolicitacaoJaDecididaException(
                    "A solicitação já foi analisada e não pode receber outra decisão."
            );
        }
        return solicitacao;
    }

    private boolean isAdmin(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN"));
    }
}
