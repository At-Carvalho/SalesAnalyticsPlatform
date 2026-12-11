
package com.salesanalyticsplatform.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<ErroResposta> tratarRecursoNaoEncontrado(
            RecursoNaoEncontradoException exception) {

        ErroResposta erro = new ErroResposta(
                404,
                "Recurso não encontrado",
                List.of(exception.getMessage())
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro);
    }

    @ExceptionHandler(RecursoDuplicadoException.class)
    public ResponseEntity<ErroResposta> tratarRecursoDuplicado(
            RecursoDuplicadoException exception) {

        ErroResposta erro = new ErroResposta(
                409,
                "Recurso duplicado",
                List.of(exception.getMessage())
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(erro);
    }

    @ExceptionHandler(OperacaoNaoPermitidaException.class)
    public ResponseEntity<ErroResposta> tratarOperacaoNaoPermitida(
            OperacaoNaoPermitidaException exception) {

        ErroResposta erro = new ErroResposta(
                409,
                "Operação não permitida",
                List.of(exception.getMessage())
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(erro);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResposta> tratarErroDeValidacao(
            MethodArgumentNotValidException exception) {

        List<String> mensagens = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(erro -> erro.getDefaultMessage())
                .distinct()
                .toList();

        ErroResposta erro = new ErroResposta(
                400,
                "Erro de validação",
                mensagens
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erro);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErroResposta> tratarViolacaoDeIntegridade(
            DataIntegrityViolationException exception) {

        ErroResposta erro = new ErroResposta(
                409,
                "Conflito com os dados existentes",
                List.of("Erro: os dados informados violam uma restrição do banco de dados")
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(erro);
    }

    public record ErroResposta(
            int status,
            String erro,
            List<String> mensagens
    ) {}
}
