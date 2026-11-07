package br.com.pontedobem.dto.usuario;

import br.com.pontedobem.entity.Usuario;
import br.com.pontedobem.enums.PerfilUsuario;

public class UsuarioRespostaDTO {

    private Long id;
    private String nome;
    private String email;
    private PerfilUsuario perfil;
    private boolean ativo;

    public UsuarioRespostaDTO(Usuario usuario){
        this.id = usuario.getId();
        this.nome = usuario.getNome();
        this.email = usuario.getEmail();
        this.perfil = usuario.getPerfil();
        this.ativo = usuario.isAtivo();
    }

    public Long getId(){
        return this.id;
    }

    public String getNome(){
        return this.nome;
    }

    public String getEmail(){
        return this.email;
    }

    public PerfilUsuario getPerfil(){
        return this.perfil;
    }

    public boolean isAtivo(){
        return this.ativo;
    }

}
