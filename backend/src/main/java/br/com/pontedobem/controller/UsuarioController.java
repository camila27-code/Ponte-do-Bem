package br.com.pontedobem.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import br.com.pontedobem.dto.usuario.UsuarioCadastroDTO;
import br.com.pontedobem.dto.usuario.UsuarioRespostaDTO;
import br.com.pontedobem.entity.Usuario;
import br.com.pontedobem.enums.PerfilUsuario;
import br.com.pontedobem.service.UsuarioService;

@RestController
@RequestMapping("/api/usuarios")
@Tag(
        name="Usuario",
        description = "Gerenciamento dos Usuarios"
)
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<UsuarioRespostaDTO> cadastrarUsuario(
        @Valid @RequestBody UsuarioCadastroDTO dto
    ){
        Usuario usuario = this.usuarioService.cadastrarUsuario(dto);

        UsuarioRespostaDTO resposta = new UsuarioRespostaDTO(usuario);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(resposta);
    }

    @PostMapping("/doadores")
    public ResponseEntity<UsuarioRespostaDTO> cadastrarUsuarioDoador(
            @Valid @RequestBody UsuarioCadastroDTO dto
    ) {
        Usuario usuario = usuarioService.cadastrarUsuario(dto, PerfilUsuario.DOADOR);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new UsuarioRespostaDTO(usuario));
    }

}
