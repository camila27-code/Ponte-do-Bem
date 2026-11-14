package br.com.pontedobem.controller.pessoa;

import br.com.pontedobem.dto.pessoa.beneficiario.tipoBeneficiario.TipoBeneficiarioCadastroDTO;
import br.com.pontedobem.dto.pessoa.beneficiario.tipoBeneficiario.TipoBeneficiarioRespostaDTO;
import br.com.pontedobem.entity.TipoBeneficiario;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.catalina.connector.Response;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;

import br.com.pontedobem.service.TipoBeneficiarioService;

import java.util.List;

@RestController
@RequestMapping("/api/tipos-beneficiarios")
@Tag(
        name = "Tipos de Beneficiários",
        description = "Gerenciamento dos tipos de beneficiarios"
)
public class TipoBeneficiarioController {

    private final TipoBeneficiarioService tipoBeneficiarioService;

    public TipoBeneficiarioController(TipoBeneficiarioService tipoBeneficiarioService){
        this.tipoBeneficiarioService = tipoBeneficiarioService;
    }

    @PostMapping
    public ResponseEntity<TipoBeneficiarioRespostaDTO> cadastrarTipoBeneficiario(
            @Valid @RequestBody TipoBeneficiarioCadastroDTO dto
    ){
        TipoBeneficiario tipoBeneficiario = this.tipoBeneficiarioService.cadastrarTipoBeneficiario(dto);

        TipoBeneficiarioRespostaDTO resposta = new TipoBeneficiarioRespostaDTO(tipoBeneficiario);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(resposta);
    }

    @GetMapping
    public ResponseEntity<List<TipoBeneficiarioRespostaDTO>> listarTodosTipos(){

        List<TipoBeneficiarioRespostaDTO> resposta =
                tipoBeneficiarioService.listarTodos()
                        .stream()
                        .map(TipoBeneficiarioRespostaDTO::new)
                        .toList();

        return ResponseEntity.ok(resposta);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipoBeneficiarioRespostaDTO> buscarTipoPorId(
            @PathVariable Long id
    ){
        TipoBeneficiario tipoBeneficiario = this.tipoBeneficiarioService.buscarPorId(id);

        TipoBeneficiarioRespostaDTO resposta = new TipoBeneficiarioRespostaDTO(tipoBeneficiario);

        return ResponseEntity.ok(resposta);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TipoBeneficiarioRespostaDTO> atualizarTipoBeneficiario(
            @PathVariable Long id,
            @Valid @RequestBody TipoBeneficiarioCadastroDTO dto
    ){
        TipoBeneficiario tipoBeneficiario = this.tipoBeneficiarioService.atualizarTipoBeneficiario(id, dto);

        TipoBeneficiarioRespostaDTO resposta = new TipoBeneficiarioRespostaDTO(tipoBeneficiario);

        return ResponseEntity.ok(resposta);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<TipoBeneficiarioRespostaDTO> deletarTipoBeneficiario(
            @PathVariable Long id
    ){
        tipoBeneficiarioService.desativarTipoBeneficiario(id);

        return  ResponseEntity.noContent().build();
    }

}
