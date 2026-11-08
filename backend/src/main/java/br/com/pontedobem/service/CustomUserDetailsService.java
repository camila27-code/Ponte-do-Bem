package br.com.pontedobem.service;

import org.springframework.stereotype.Service;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import br.com.pontedobem.entity.Usuario;
import br.com.pontedobem.repository.UsuarioRepository;
import br.com.pontedobem.security.UsuarioDetails;

@Service
public class CustomUserDetailsService implements UserDetailsService{

    private final UsuarioRepository usuarioRepository;

    public CustomUserDetailsService(UsuarioRepository usuarioRepository){
        this.usuarioRepository = usuarioRepository;
    }

    
    @Override 
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

                Usuario usuario = usuarioRepository.findByEmail(email)
                        .orElseThrow(()-> new UsernameNotFoundException(
                            "Usuário não encontrado"
                        ));
                    
                    return new UsuarioDetails(usuario);
            } 
}
