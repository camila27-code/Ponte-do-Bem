package br.com.pontedobem.dto.pessoa.doador;

import br.com.pontedobem.entity.Doador;

public class DoadorRespostaDTO {

    private Long id;
    private String nome;
    private String telefone;
    private String email;
    private String endereco;
    private boolean ativo;

    public DoadorRespostaDTO(Doador doador){
        this.id = doador.getId();
        this.nome = doador.getNome();
        this.telefone = doador.getTelefone();
        this.email = doador.getEmail();
        this.endereco = doador.getEndereco();
        this.ativo = doador.isAtivo();
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }

    public String getEndereco() {
        return endereco;
    }

    public boolean isAtivo() {
        return ativo;
    }
}
