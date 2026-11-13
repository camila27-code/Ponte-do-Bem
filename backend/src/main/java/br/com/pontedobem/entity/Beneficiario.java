package br.com.pontedobem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.FetchType;

@Entity
@Table(name = "bno_beneficiario")
public class Beneficiario extends Pessoa {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tbo_id", nullable = false)
    private TipoBeneficiario tipoBeneficiario;

    protected Beneficiario(){
        super();
    }

    public Beneficiario(
            String nome,
            String telefone,
            String email,
            String endereco,
            TipoBeneficiario tipoBeneficiario
    ) {
        super(nome, telefone, email, endereco);
        this.tipoBeneficiario = tipoBeneficiario;
    }

    public TipoBeneficiario getTipoBeneficiario(){
        return this.tipoBeneficiario;
    }

    public void setTipoBeneficiario(TipoBeneficiario tipoBeneficiario){
        this.tipoBeneficiario = tipoBeneficiario;
    }
}
