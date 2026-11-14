package br.com.pontedobem.dto.pessoa.beneficiario.tipoBeneficiario;

import br.com.pontedobem.entity.TipoBeneficiario;

public class TipoBeneficiarioRespostaDTO {

    private Long id;
    private String nome;
    private String descricao;
    private boolean ativo;

    public TipoBeneficiarioRespostaDTO(TipoBeneficiario tipoBeneficiario){
        this.id = tipoBeneficiario.getId();
        this.nome = tipoBeneficiario.getNome();
        this.descricao = tipoBeneficiario.getDescricao();
        this.ativo = tipoBeneficiario.isAtivo();
    }

    public String getDescricao() {
        return descricao;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public boolean isAtivo() {
        return ativo;
    }
}
