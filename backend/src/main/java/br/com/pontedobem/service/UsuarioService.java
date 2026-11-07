package br.com.pontedobem.service;

import org.springframework.stereotype.Service;

import br.com.pontedobem.repository.UsuarioRepository;
import br.com.pontedobem.enums.PerfilUsuario;
import br.com.pontedobem.entity.Usuario;
import br.com.pontedobem.dto.usuario.UsuarioCadastroDTO;
import br.com.pontedobem.exception.EmailJaCadastradoException;

import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder){
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder; 
    }

    public boolean existeAdminCadastrado(){
        return this.usuarioRepository.existsByPerfil(PerfilUsuario.ADMIN);
    }

    public Usuario cadastrarUsuario(UsuarioCadastroDTO dto){

        if(this.usuarioRepository.existsByEmail(dto.getEmail())){
            throw new EmailJaCadastradoException("E-mail já cadastrado");
        }

        String senhaHash = this.passwordEncoder.encode(dto.getSenha());

        Usuario usuario = new Usuario(
            dto.getNome(),
            dto.getEmail(),
            senhaHash
        );

        return this.usuarioRepository.save(usuario);
    }

}
