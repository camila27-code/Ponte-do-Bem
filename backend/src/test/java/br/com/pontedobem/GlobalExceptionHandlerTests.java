package br.com.pontedobem;

import br.com.pontedobem.dto.usuario.UsuarioCadastroDTO;
import br.com.pontedobem.exception.EmailJaCadastradoException;
import br.com.pontedobem.exception.GlobalExceptionHandler;
import br.com.pontedobem.exception.RecursoNaoEncontradoException;
import jakarta.validation.Valid;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class GlobalExceptionHandlerTests {

    private MockMvc mockMvc;

    @BeforeEach
    void configurar() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(new TestController())
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void deveRetornar400QuandoValidacaoFalhar() throws Exception {
        mockMvc.perform(post("/test/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.mensagem").value("Erro de validação dos dados"))
                .andExpect(jsonPath("$.erros").isMap());
    }

    @Test
    void deveRetornar400QuandoJsonEstiverMalformado() throws Exception {
        mockMvc.perform(post("/test/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.mensagem").value(
                        "Corpo da requisição inválido ou JSON malformado."
                ));
    }

    @Test
    void deveRetornar400QuandoIdNaoForNumerico() throws Exception {
        mockMvc.perform(get("/test/abc"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.mensagem").value("Parâmetro inválido"));
    }

    @Test
    void deveRetornar404QuandoRecursoNaoExistir() throws Exception {
        mockMvc.perform(get("/test/recurso-inexistente"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value("404"));
    }

    @Test
    void deveRetornar409QuandoEmailJaExistir() throws Exception {
        mockMvc.perform(get("/test/email-conflitante"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value("409"));
    }

    @RestController
    @RequestMapping("/test")
    static class TestController {

        @PostMapping("/usuarios")
        public void cadastrar(@Valid @RequestBody UsuarioCadastroDTO dto) {
        }

        @GetMapping("/{id}")
        public String buscarPorId(@PathVariable Long id) {
            return id.toString();
        }

        @GetMapping("/recurso-inexistente")
        public void recursoInexistente() {
            throw new RecursoNaoEncontradoException("Recurso não encontrado.");
        }

        @GetMapping("/email-conflitante")
        public void emailConflitante() {
            throw new EmailJaCadastradoException("E-mail já cadastrado.");
        }
    }
}
