package br.com.pontedobem.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.PrePersist;
import jakarta.persistence.OneToOne;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;

@Entity
@Table(name = "psa_pessoa")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Pessoa {

    @OneToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "uso_id", unique = true, nullable = true)
    private Usuario usuario;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "psa_id")
    private Long id;

    @Column(name = "psa_nome", nullable = false, length = 150)
    private String nome;

    @Column(name = "psa_telefone", length = 20)
    private String telefone;

    @Column(name = "psa_email", length = 150)
    private String email;

    @Column(name = "psa_endereco", length = 255)
    private String endereco;

    @Column(name = "psa_data_cadastro", nullable = false, updatable = false)
    private LocalDateTime dataCadastro;

    @Column(name = "psa_ativo", nullable = false)
    private boolean ativo = true;

    protected Pessoa() {
    }

    protected Pessoa(
            String nome,
            String telefone,
            String email,
            String endereco) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.endereco = endereco;
    }

    @PrePersist
    protected void prePersist() {
        this.dataCadastro = LocalDateTime.now();
    }

    public Usuario getUsuario() {
    return this.usuario;
    }
    
    public Long getId() {
        return this.id;
    }

    public String getNome() {
        return this.nome;
    }

    public String getTelefone() {
        return this.telefone;
    }

    public String getEmail() {
        return this.email;
    }

    public String getEndereco() {
        return this.endereco;
    }

    public LocalDateTime getDataCadastro() {
        return this.dataCadastro;
    }

    public boolean isAtivo() {
        return this.ativo;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

}