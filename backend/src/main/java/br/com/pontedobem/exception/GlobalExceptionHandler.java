
package br.com.pontedobem.exception;

import jakarta.validation.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.Map;
import java.util.LinkedHashMap;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<Map<String, Object>> handleFalhaAutenticacao(
            AuthenticationException exception
    ) {
        Map<String, Object> resposta = Map.of(
                "status", HttpStatus.UNAUTHORIZED.value(),
                "mensagem", "Email ou senha inválidos."
        );

        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(resposta);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Map<String, Object>> handleAcessoNegado(
            AccessDeniedException exception
    ) {
        Map<String, Object> resposta = Map.of(
                "status", HttpStatus.FORBIDDEN.value(),
                "mensagem", "Você não possui permissão para acessar este recurso."
        );

        return ResponseEntity
                .status(HttpStatus.FORBIDDEN)
                .body(resposta);
    }

    @ExceptionHandler(EmailJaCadastradoException.class)
    public ResponseEntity<Map<String, String>> handleEmailJaCadastrado(
            EmailJaCadastradoException exception
    ) {
        Map<String, String> resposta = Map.of(
                "status", "409",
                "mensagem", exception.getMessage()
        );

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(resposta);
    }

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<Map<String, String>> handleRecursoNaoEncontrado(
            RecursoNaoEncontradoException exception
    ){
        Map<String, String> resposta = Map.of(
                "status", "404",
                "mensagem", exception.getMessage()
        );

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(resposta);
    }

    @ExceptionHandler(RegraNegocioException.class)
    public ResponseEntity<Map<String, String>> handleRegraNegocio(
            RegraNegocioException exception
    ) {
        Map<String, String> resposta = Map.of(
                "status", "400",
                "mensagem", exception.getMessage()
        );
        return ResponseEntity.badRequest().body(resposta);
    }

    @ExceptionHandler(SolicitacaoJaDecididaException.class)
    public ResponseEntity<Map<String, String>> handleSolicitacaoJaDecidida(
            SolicitacaoJaDecididaException exception
    ) {
        Map<String, String> resposta = Map.of(
                "status", "409",
                "mensagem", exception.getMessage()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(resposta);
    }

    @ExceptionHandler(NomeJaCadastradoException.class)
    public ResponseEntity<Map<String, String>> handleNomeJaCadastrado(
            NomeJaCadastradoException exception
    ){
        Map<String, String> resposta = Map.of(
                "status", "409",
                "mensagem", exception.getMessage()
        );
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(resposta);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleErroValidacao(
            MethodArgumentNotValidException exception
    ) {

        Map<String, String> erros = new LinkedHashMap<>();

        exception.getBindingResult()
                .getFieldErrors()
                .forEach(erro -> erros.putIfAbsent(
                        erro.getField(),
                        erro.getDefaultMessage()
                ));

        Map<String, Object> resposta = Map.of(
                "status", 400,
                "mensagem", "Erro de validação dos dados",
                "erros", erros
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(resposta);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> handleCorpoNaoLegivel(
            HttpMessageNotReadableException exception
    ) {
        Map<String, Object> resposta = Map.of(
                "status", HttpStatus.BAD_REQUEST.value(),
                "mensagem", "Corpo da requisição inválido ou JSON malformado.",
                "erros", Map.of()
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(resposta);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Map<String, Object>> handleParametroInvalido(
            MethodArgumentTypeMismatchException exception
    ) {
        Map<String, String> erros = Map.of(
                exception.getName(),
                "Informe um valor válido para este parâmetro."
        );

        Map<String, Object> resposta = Map.of(
                "status", HttpStatus.BAD_REQUEST.value(),
                "mensagem", "Parâmetro inválido",
                "erros", erros
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(resposta);
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<Map<String, Object>> handleParametroObrigatorio(
            MissingServletRequestParameterException exception
    ) {
        Map<String, String> erros = Map.of(
                exception.getParameterName(),
                "Este parâmetro é obrigatório."
        );

        Map<String, Object> resposta = Map.of(
                "status", HttpStatus.BAD_REQUEST.value(),
                "mensagem", "Parâmetro obrigatório não informado",
                "erros", erros
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(resposta);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Map<String, Object>> handleViolacaoDeRestricao(
            ConstraintViolationException exception
    ) {
        Map<String, String> erros = new LinkedHashMap<>();

        exception.getConstraintViolations().forEach(violacao ->
                erros.putIfAbsent(
                        violacao.getPropertyPath().toString(),
                        violacao.getMessage()
                ));

        Map<String, Object> resposta = Map.of(
                "status", HttpStatus.BAD_REQUEST.value(),
                "mensagem", "Erro de validação dos dados",
                "erros", erros
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(resposta);
    }

    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public ResponseEntity<Map<String, Object>> handleTipoConteudoNaoSuportado(
            HttpMediaTypeNotSupportedException exception
    ) {
        Map<String, Object> resposta = Map.of(
                "status", HttpStatus.UNSUPPORTED_MEDIA_TYPE.value(),
                "mensagem", "Tipo de conteúdo não suportado."
        );

        return ResponseEntity
                .status(HttpStatus.UNSUPPORTED_MEDIA_TYPE)
                .body(resposta);
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Map<String, Object>> handleMetodoNaoSuportado(
            HttpRequestMethodNotSupportedException exception
    ) {
        Map<String, Object> resposta = Map.of(
                "status", HttpStatus.METHOD_NOT_ALLOWED.value(),
                "mensagem", "Método HTTP não suportado para esta rota."
        );

        return ResponseEntity
                .status(HttpStatus.METHOD_NOT_ALLOWED)
                .body(resposta);
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<Map<String, Object>> handleRotaNaoEncontrada(
            NoResourceFoundException exception
    ) {
        Map<String, Object> resposta = Map.of(
                "status", HttpStatus.NOT_FOUND.value(),
                "mensagem", "Recurso ou rota não encontrado."
        );

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(resposta);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, Object>> handleConflitoDeDados(
            DataIntegrityViolationException exception
    ) {
        Map<String, Object> resposta = Map.of(
                "status", HttpStatus.CONFLICT.value(),
                "mensagem", "Não foi possível concluir a operação devido a dados conflitantes ou inválidos.",
                "erros", Map.of()
        );

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(resposta);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> handleArgumentoInvalido(
            IllegalArgumentException exception
    ) {
        Map<String, Object> resposta = Map.of(
                "status", HttpStatus.BAD_REQUEST.value(),
                "mensagem", "Dados informados são inválidos."
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(resposta);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleErroInesperado(
            Exception exception
    ) {
        Map<String, Object> resposta = Map.of(
                "status", HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "mensagem", "Erro interno inesperado."
        );

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(resposta);
    }
}
