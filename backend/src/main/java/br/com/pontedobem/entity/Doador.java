package br.com.pontedobem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "ddr_doador")
public class Doador extends Pessoa {

    protected Doador() {
        super();
    }

    public Doador(
            String nome,
            String telefone,
            String email,
            String endereco
    ){
        super(nome, telefone, email, endereco);
    }
}
