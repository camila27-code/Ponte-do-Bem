package br.com.pontedobem.controller.pessoa;

import br.com.pontedobem.dto.pessoa.beneficiario.BeneficiarioCadastroDTO;
import br.com.pontedobem.dto.pessoa.beneficiario.BeneficiarioRespostaDTO;
import br.com.pontedobem.entity.Beneficiario;
import br.com.pontedobem.service.BeneficiarioService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/beneficiarios")
@Tag(
        name="Beneficiarios",
        description = "Gerenciamento dos beneficiarios"
)
public class BeneficiarioController {

    private final BeneficiarioService beneficiarioService;

    public BeneficiarioController(BeneficiarioService beneficiarioService){
        this.beneficiarioService = beneficiarioService;
    }

    @PostMapping
    public ResponseEntity<BeneficiarioRespostaDTO> cadastrarBeneficiario(
            @Valid @RequestBody BeneficiarioCadastroDTO dto
            ){
        Beneficiario beneficiario = this.beneficiarioService.cadastrarBeneficiario(dto);

        BeneficiarioRespostaDTO resposta = new BeneficiarioRespostaDTO(beneficiario);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(resposta);

    }

    @GetMapping
    public ResponseEntity<List<BeneficiarioRespostaDTO>> listarTodosBeneficiarios(){

        List<BeneficiarioRespostaDTO> resposta = this.beneficiarioService.listarTodos()
                .stream()
                .map(BeneficiarioRespostaDTO::new)
                .toList();

        return ResponseEntity.ok(resposta);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BeneficiarioRespostaDTO> buscarBeneficiarioPorId(
            @PathVariable Long id
    ){
        Beneficiario beneficiario = this.beneficiarioService.buscarPorId(id);

        BeneficiarioRespostaDTO resposta = new BeneficiarioRespostaDTO(beneficiario);

        return ResponseEntity.ok(resposta);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BeneficiarioRespostaDTO> atualizarBeneficiario(
            @PathVariable Long id,
            @Valid @RequestBody BeneficiarioCadastroDTO dto
    ) {
        BeneficiarioRespostaDTO resposta =
                beneficiarioService.atualizarBeneficiario(id, dto);

        return ResponseEntity.ok(resposta);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BeneficiarioRespostaDTO> deletarBeneficiario(
            @PathVariable Long id
    ){
        this.beneficiarioService.desativarBeneficiario(id);

        return ResponseEntity.noContent().build();
    }
}
