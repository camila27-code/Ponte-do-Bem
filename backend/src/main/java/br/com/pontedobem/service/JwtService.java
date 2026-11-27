
package br.com.pontedobem.service;

import java.time.Instant;
import java.util.List;

import br.com.pontedobem.security.UsuarioDetails;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

@Service
public class JwtService {

    private final JwtEncoder jwtEncoder;
    private final long expirationSeconds;

    public JwtService(
            JwtEncoder jwtEncoder,
            @Value("${jwt.expiration-seconds}") long expirationSeconds
    ) {
        this.jwtEncoder = jwtEncoder;
        this.expirationSeconds = expirationSeconds;
    }

    public String gerarToken(Authentication authentication) {

        Instant agora = Instant.now();

        List<String> authorities = authentication.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .toList();

        JwtClaimsSet.Builder claimsBuilder = JwtClaimsSet.builder()
                .issuer("ponte-do-bem")
                .subject(authentication.getName())
                .issuedAt(agora)
                .expiresAt(agora.plusSeconds(expirationSeconds))
                .claim("authorities", authorities);

        if (authentication.getPrincipal() instanceof UsuarioDetails usuarioDetails) {
            claimsBuilder
                    .claim("perfil", usuarioDetails.getUsuario().getPerfil().name())
                    .claim(
                            "deveAlterarSenha",
                            usuarioDetails.getUsuario().isDeveAlterarSenha()
                    );
        }

        JwtClaimsSet claims = claimsBuilder.build();

        JwsHeader header = JwsHeader
                .with(MacAlgorithm.HS256)
                .build();

        JwtEncoderParameters parameters =
                JwtEncoderParameters.from(header, claims);

        return jwtEncoder.encode(parameters).getTokenValue();
    }
}
