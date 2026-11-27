package br.com.pontedobem.dto.solicitacao;

import br.com.pontedobem.entity.Solicitacao;
import br.com.pontedobem.enums.StatusSolicitação;

public class SolicitacaoRespostaDTO {

    private final Long id;
    private final Long beneficiarioId;
    private final String beneficiarioNome;
    private final Long itemId;
    private final String itemNome;
    private final Integer quantidadeSolicitada;
    private final String justificativa;
    private final StatusSolicitação status;
    private final String motivoRecusa;

    public SolicitacaoRespostaDTO(Solicitacao solicitacao) {
        this.id = solicitacao.getId();
        this.beneficiarioId = solicitacao.getBeneficiario().getId();
        this.beneficiarioNome = solicitacao.getBeneficiario().getNome();
        this.itemId = solicitacao.getItem().getId();
        this.itemNome = solicitacao.getItem().getNome();
        this.quantidadeSolicitada = solicitacao.getQuantidadeSolicitada();
        this.justificativa = solicitacao.getJustificativa();
        this.status = solicitacao.getStatus();
        this.motivoRecusa = solicitacao.getMotivoRecusa();
    }

    public Long getId() {
        return id;
    }

    public Long getBeneficiarioId() {
        return beneficiarioId;
    }

    public String getBeneficiarioNome() {
        return beneficiarioNome;
    }

    public Long getItemId() {
        return itemId;
    }

    public String getItemNome() {
        return itemNome;
    }

    public Integer getQuantidadeSolicitada() {
        return quantidadeSolicitada;
    }

    public String getJustificativa() {
        return justificativa;
    }

    public StatusSolicitação getStatus() {
        return status;
    }

    public String getMotivoRecusa() {
        return motivoRecusa;
    }
}
