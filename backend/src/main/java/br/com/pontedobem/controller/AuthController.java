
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
import br.com.pontedobem.service.AuthService;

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
}
