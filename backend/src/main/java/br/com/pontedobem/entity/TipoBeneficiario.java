package br.com.pontedobem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;

@Entity
@Table(name="tbo_tipo_beneficiario")
public class TipoBeneficiario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tbo_id")
    private Long id;

    @Column(name = "tbo_nome", nullable = false, unique = true, length = 100)
    private String nome;

    @Column(name = "tbo_descricao", length = 255)
    private String descricao;

    @Column(name = "tbo_ativo", nullable = false)
    private boolean ativo = true;

    protected TipoBeneficiario() {}

    public TipoBeneficiario(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public Long getId() {
        return this.id;
    }

    public String getNome() {
        return this.nome;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public boolean isAtivo() {
        return this.ativo;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}
