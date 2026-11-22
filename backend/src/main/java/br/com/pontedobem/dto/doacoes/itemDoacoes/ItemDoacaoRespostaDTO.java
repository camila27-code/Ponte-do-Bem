package br.com.pontedobem.dto.doacoes.itemDoacoes;

import br.com.pontedobem.entity.ItemDoacao;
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
            ItemDoacao itemDoacao
    ) {
        this.id = itemDoacao.getId();
        this.nome = itemDoacao.getNome();
        this.categoriaItem = itemDoacao.getCategoriaItem();
        this.descricao = itemDoacao.getDescricao();
        this.quantidade = itemDoacao.getQuantidade();
        this.estadoConservacao = itemDoacao.getEstadoConservacao();
        this.dataCadastro = itemDoacao.getDataCadastro();
        this.statusItemDoacao = itemDoacao.getStatus();
        this.ativo = itemDoacao.isAtivo();
        this.doadorId = itemDoacao.getDoador().getId();
        this.doadorNome = itemDoacao.getDoador().getNome();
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
