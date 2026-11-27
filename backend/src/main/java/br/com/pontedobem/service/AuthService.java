
package br.com.pontedobem.service;

import org.springframework.stereotype.Service;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import br.com.pontedobem.dto.usuario.AlterarSenhaDTO;
import br.com.pontedobem.dto.usuario.UsuarioLoginDTO;
import br.com.pontedobem.entity.Usuario;
import br.com.pontedobem.exception.RecursoNaoEncontradoException;
import br.com.pontedobem.repository.UsuarioRepository;
import br.com.pontedobem.security.UsuarioDetails;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
            AuthenticationManager authenticationManager,
            JwtService jwtService,
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public String autenticar(UsuarioLoginDTO dto) {

        Authentication authentication =
                authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                        dto.getEmail(),
                        dto.getSenha()
                    )
                );

        return jwtService.gerarToken(authentication);
    }

    @Transactional
    public String alterarSenhaProvisoria(String email, AlterarSenhaDTO dto) {
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Usuário não encontrado."
                ));

        if (!usuario.isDeveAlterarSenha()) {
            throw new org.springframework.security.access.AccessDeniedException(
                    "A conta não está aguardando alteração de senha."
            );
        }

        usuario.setPassword(passwordEncoder.encode(dto.getNovaSenha()));
        usuario.setDeveAlterarSenha(false);
        usuarioRepository.save(usuario);

        UsuarioDetails usuarioDetails = new UsuarioDetails(usuario);
        Authentication authentication = new UsernamePasswordAuthenticationToken(
                usuarioDetails,
                null,
                usuarioDetails.getAuthorities()
        );
        return jwtService.gerarToken(authentication);
    }
}
