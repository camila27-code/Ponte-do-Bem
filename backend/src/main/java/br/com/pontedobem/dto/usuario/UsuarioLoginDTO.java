package br.com.pontedobem.dto.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class UsuarioLoginDTO {

    @NotBlank(message = "O e-mail é obrigatorio")
    @Email(message = "Informe um email valido")
    private String email;

    @NotBlank(message = "A senha é obrigatorio")
    private String senha;

    public UsuarioLoginDTO(){}

    public String getEmail(){
        return this.email;
    }

    public String getSenha(){
        return this.senha;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public void setSenha(String senha){
        this.senha = senha;
    }
}
