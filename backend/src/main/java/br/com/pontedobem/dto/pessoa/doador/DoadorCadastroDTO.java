package br.com.pontedobem.dto.pessoa.doador;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class DoadorCadastroDTO {

    @NotBlank(message = "Nome é obrigatório")
    @Size(max = 150, message = "O nome deve ter no maximo 150 caracteres")
    private String nome;

    @NotBlank(message = "Telefone é obrigatório")
    @Size(max = 20, message = "O telefone deve ter no maximo 20 caracteres")
    private String telefone;

    @NotBlank(message = "Email é obrigatório")
    @Size(max = 150, message = "O email deve ter no maximo 150 caracteres")
    @Email(message = "Informe um email valido")
    private String email;

    @NotBlank(message = "Endereco é obrigatório")
    @Size(max = 255, message = "O endereço deve ter no maximo 255 caracteres")
    private String endereco;

    public DoadorCadastroDTO(){}

    public String getNome(){
        return this.nome;
    }

    public String getTelefone(){
        return this.telefone;
    }

    public String getEmail(){
        return this.email;
    }

    public String getEndereco(){
        return this.endereco;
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
}
