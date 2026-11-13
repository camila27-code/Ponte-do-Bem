
package br.com.pontedobem.controller;

import java.util.Map;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/teste")
public class TesteAutenticacaoController {

    @GetMapping("/protegido")
    public Map<String, String> testarAutenticacao(
            Authentication authentication
    ) {
        return Map.of(
            "mensagem", "Autenticação realizada com sucesso!",
            "usuario", authentication.getName(),
            "autoridades", authentication.getAuthorities().toString()
        );
    }
}
