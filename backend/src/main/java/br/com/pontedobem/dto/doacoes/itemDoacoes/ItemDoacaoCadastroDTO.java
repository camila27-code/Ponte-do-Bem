package br.com.pontedobem.dto.doacoes.itemDoacoes;

import br.com.pontedobem.enums.CategoriaItem;
import br.com.pontedobem.enums.EstadoConservacao;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class ItemDoacaoCadastroDTO {

    @NotBlank(message = "Nome é obrigatorio")
    @Size(max = 150, message = "O maximo de caracteres é 150")
    private String nome;

    @NotNull(message = "Selecionar a categoria é obrigatorio")
    private CategoriaItem categoriaItem;

    @Size(max = 2000, message = "A descrição deve ter no máximo 2000 caracteres")
    private String descricao;

    @NotNull(message = "Quantidade é obrigatorio")
    @Min(value = 1, message = "A quantidade deve ser maior que zero")
    private Integer quantidade;

    @NotNull(message = "Selecionar o estado de conservação é obrigatorio")
    private EstadoConservacao estadoConservacao;

    @NotNull(message = "Doador é obrigatório")
    @Positive(message = "Informe um ID de doador válido")
    private Long doadorId;

    public ItemDoacaoCadastroDTO(){}

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public CategoriaItem getCategoriaItem() {
        return categoriaItem;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public EstadoConservacao getEstadoConservacao() {
        return estadoConservacao;
    }

    public Long getDoadorId() {
        return doadorId;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setCategoriaItem(CategoriaItem categoriaItem) {
        this.categoriaItem = categoriaItem;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public void setEstadoConservacao(EstadoConservacao estadoConservacao) {
        this.estadoConservacao = estadoConservacao;
    }

    public void setDoadorId(Long doadorId) {
        this.doadorId = doadorId;
    }
}
