package br.com.pontedobem.controller.pessoa;

import br.com.pontedobem.dto.pessoa.doador.DoadorCadastroDTO;
import br.com.pontedobem.dto.pessoa.doador.DoadorRespostaDTO;
import br.com.pontedobem.entity.Doador;
import br.com.pontedobem.service.DoadorService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doador")
@Tag(
        name = "Doador",
        description = "Gerenciamento de doador"
)
public class DoadorController {

    private final DoadorService doadorService;

    public DoadorController(DoadorService doadorService){
        this.doadorService = doadorService;
    }

    @PostMapping
    public ResponseEntity<DoadorRespostaDTO> cadastrarDoador(
            @Valid @RequestBody DoadorCadastroDTO dto
            ){
        Doador doador = this.doadorService.cadastrarDoador(dto);

        DoadorRespostaDTO resposta = new DoadorRespostaDTO(doador);

        return  ResponseEntity
                .status(HttpStatus.CREATED)
                .body(resposta);
    }

    @GetMapping
    public ResponseEntity<List<DoadorRespostaDTO>> listarTodosDoadores(){
        List<DoadorRespostaDTO> resposta =
                this.doadorService.listarTodos()
                        .stream()
                        .map(DoadorRespostaDTO::new)
                        .toList();

        return ResponseEntity.ok(resposta);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DoadorRespostaDTO> buscarDoadorPorId(
            @PathVariable Long id
    ){
        Doador doador = this.doadorService.buscarPorId(id);

        DoadorRespostaDTO resposta = new DoadorRespostaDTO(doador);

        return ResponseEntity.ok(resposta);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DoadorRespostaDTO> atualizarDoador(
            @PathVariable Long id,
            @Valid @RequestBody DoadorCadastroDTO dto
    ){
        Doador doador = this.doadorService.atualizarDoador(id, dto);

        DoadorRespostaDTO resposta = new DoadorRespostaDTO(doador);

        return ResponseEntity.ok(resposta);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<DoadorRespostaDTO> deletarDoador(
            @PathVariable Long id
    ){
        this.doadorService.desativarDoador(id);

        return ResponseEntity.noContent().build();
    }
}
