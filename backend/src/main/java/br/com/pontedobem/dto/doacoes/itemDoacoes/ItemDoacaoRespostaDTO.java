package br.com.pontedobem.dto.doacoes.itemDoacoes;

import br.com.pontedobem.enums.CategoriaItem;
import br.com.pontedobem.enums.EstadoConservacao;
import br.com.pontedobem.enums.StatusItemDoacao;

import java.time.LocalDateTime;

public class ItemDoacaoRespostaDTO {

    private Long id;
    private String nome;
    private CategoriaItem categoriaItem;
    private String descricao;
    private Integer quantidade;
    private EstadoConservacao estadoConservacao;
    private LocalDateTime dataCadastro;
    private StatusItemDoacao statusItemDoacao;
    private boolean ativo;
    private Long doadorId;
    private String doadorNome;

    public ItemDoacaoRespostaDTO(
            Long id,
            String nome,
            CategoriaItem categoriaItem,
            String descricao,
            Integer quantidade,
            EstadoConservacao estadoConservacao,
            LocalDateTime dataCadastro,
            StatusItemDoacao statusItemDoacao,
            boolean ativo,
            Long doadorId,
            String doadorNome
    ) {
        this.id = id;
        this.nome = nome;
        this.categoriaItem = categoriaItem;
        this.descricao = descricao;
        this.quantidade = quantidade;
        this.estadoConservacao = estadoConservacao;
        this.dataCadastro = dataCadastro;
        this.statusItemDoacao = statusItemDoacao;
        this.ativo = ativo;
        this.doadorId = doadorId;
        this.doadorNome = doadorNome;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public CategoriaItem getCategoriaItem() {
        return categoriaItem;
    }

    public String getDescricao() {
        return descricao;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public EstadoConservacao getEstadoConservacao() {
        return estadoConservacao;
    }

    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    public StatusItemDoacao getStatusItemDoacao() {
        return statusItemDoacao;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public Long getDoadorId() {
        return doadorId;
    }

    public String getDoadorNome() {
        return doadorNome;
    }
}
