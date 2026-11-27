package br.com.pontedobem.dto.solicitacao;

import jakarta.validation.constraints.Size;

public class SolicitacaoRecusaDTO {

    @Size(max = 4000, message = "O motivo da recusa deve ter no máximo 4000 caracteres")
    private String motivoRecusa;

    public String getMotivoRecusa() {
        return motivoRecusa;
    }

    public void setMotivoRecusa(String motivoRecusa) {
        this.motivoRecusa = motivoRecusa;
    }
}
