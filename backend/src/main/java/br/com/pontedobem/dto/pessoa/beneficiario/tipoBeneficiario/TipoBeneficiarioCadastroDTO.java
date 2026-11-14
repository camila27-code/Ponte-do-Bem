
package br.com.pontedobem.dto.pessoa.beneficiario.tipoBeneficiario;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class TipoBeneficiarioCadastroDTO {

    @NotBlank(message = "O nome é obrigatório")
    @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres")
    private String nome;

    @Size(max = 255, message = "A descrição deve ter no máximo 255 caracteres")
    private String descricao;

    public TipoBeneficiarioCadastroDTO() {}

    public String getNome() {
        return this.nome;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
