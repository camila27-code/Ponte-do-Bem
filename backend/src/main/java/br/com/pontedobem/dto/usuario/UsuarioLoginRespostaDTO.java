
package br.com.pontedobem.dto.usuario;

public class UsuarioLoginRespostaDTO {

    private String accessToken;
    private String tokenType;
    private long expiresIn;

    public UsuarioLoginRespostaDTO(
            String accessToken,
            long expiresIn
    ) {
        this.accessToken = accessToken;
        this.tokenType = "Bearer";
        this.expiresIn = expiresIn;
    }

    public String getAccessToken() {
        return this.accessToken;
    }

    public String getTokenType() {
        return this.tokenType;
    }

    public long getExpiresIn() {
        return this.expiresIn;
    }
}
