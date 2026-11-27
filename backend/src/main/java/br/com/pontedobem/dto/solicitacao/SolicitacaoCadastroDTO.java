package br.com.pontedobem.dto.solicitacao;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class SolicitacaoCadastroDTO {

    @Positive(message = "Informe um beneficiário válido")
    private Long beneficiarioId;

    @NotNull(message = "O item é obrigatório")
    @Positive(message = "Informe um item válido")
    private Long itemId;

    @NotNull(message = "A quantidade solicitada é obrigatória")
    @Positive(message = "A quantidade solicitada deve ser maior que zero")
    private Integer quantidadeSolicitada;

    @NotBlank(message = "A justificativa é obrigatória")
    @Size(max = 4000, message = "A justificativa deve ter no máximo 4000 caracteres")
    private String justificativa;

    public Long getBeneficiarioId() {
        return beneficiarioId;
    }

    public void setBeneficiarioId(Long beneficiarioId) {
        this.beneficiarioId = beneficiarioId;
    }

    public Long getItemId() {
        return itemId;
    }

    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }

    public Integer getQuantidadeSolicitada() {
        return quantidadeSolicitada;
    }

    public void setQuantidadeSolicitada(Integer quantidadeSolicitada) {
        this.quantidadeSolicitada = quantidadeSolicitada;
    }

    public String getJustificativa() {
        return justificativa;
    }

    public void setJustificativa(String justificativa) {
        this.justificativa = justificativa;
    }
}
