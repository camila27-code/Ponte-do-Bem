
package br.com.pontedobem.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import br.com.pontedobem.dto.usuario.UsuarioLoginDTO;
import br.com.pontedobem.dto.usuario.UsuarioLoginRespostaDTO;
import br.com.pontedobem.dto.usuario.AlterarSenhaDTO;
import br.com.pontedobem.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final long expirationSeconds;

    public AuthController(
            AuthService authService,
            @Value("${jwt.expiration-seconds}") long expirationSeconds
    ) {
        this.authService = authService;
        this.expirationSeconds = expirationSeconds;
    }

    @PostMapping("/login")
    public ResponseEntity<UsuarioLoginRespostaDTO> login(
            @Valid @RequestBody UsuarioLoginDTO dto
    ) {
        String token = authService.autenticar(dto);

        UsuarioLoginRespostaDTO resposta =
                new UsuarioLoginRespostaDTO(
                    token,
                    expirationSeconds
                );

        return ResponseEntity.ok(resposta);
    }

    @PostMapping("/alterar-senha")
    public ResponseEntity<UsuarioLoginRespostaDTO> alterarSenha(
            @Valid @RequestBody AlterarSenhaDTO dto,
            Authentication authentication
    ) {
        String token = authService.alterarSenhaProvisoria(
                authentication.getName(),
                dto
        );
        return ResponseEntity.status(HttpStatus.OK)
                .body(new UsuarioLoginRespostaDTO(token, expirationSeconds));
    }
}
