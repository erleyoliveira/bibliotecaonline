package br.com.spassu.bibliotecaonline.exception;

import jakarta.persistence.EntityNotFoundException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.InvalidDataAccessApiUsageException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Date;
import java.util.List;


@RestControllerAdvice
public class ExceptionHandlerGlobal {

    private static final Logger logger = LogManager.getLogger(ExceptionHandlerGlobal.class);

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Erro> exceptionGenerica(Exception e) {
        logger.error("Ocorreu um erro inesperado", e);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Erro.builder()
                .codigo(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .status(HttpStatus.INTERNAL_SERVER_ERROR.name())
                .mensagensErro(List.of("Ocorreu um erro inesperado. Tente novamente mais tarde!"))
                .mensagemExcecao(e.getMessage())
                .data(new Date())
                .build());
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Erro> exceptionMetodoNaoSuportado(Exception e) {
        logger.error("Erro no método da requisição", e);
        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).body(Erro.builder()
                .codigo(HttpStatus.METHOD_NOT_ALLOWED.value())
                .status(HttpStatus.METHOD_NOT_ALLOWED.name())
                .mensagensErro(List.of("O método da requisição não é suportado."))
                .mensagemExcecao(e.getMessage())
                .data(new Date())
                .build());
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Erro> exceptionNaoEncontrado(EntityNotFoundException e) {
        logger.error("Objeto não encontrado", e);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Erro.builder()
                .codigo(HttpStatus.NOT_FOUND.value())
                .status(HttpStatus.NOT_FOUND.name())
                .mensagensErro(List.of("Desculpe! Não conseguimos encontrar o que você procura."))
                .mensagemExcecao(e.getMessage())
                .data(new Date())
                .build());
    }

    @ExceptionHandler({
            MethodArgumentNotValidException.class,
            DataIntegrityViolationException.class,
            InvalidDataAccessApiUsageException.class,
            RegistroExistenteException.class
    })
    public ResponseEntity<Erro> exceptionObjetoIncompleto(Exception e) {
        logger.error("Objeto com informações incompletas ou incorretas", e);

        List<String> mensagensErro;
        if (e instanceof MethodArgumentNotValidException) {
            mensagensErro = ((MethodArgumentNotValidException) e).getBindingResult()
                    .getFieldErrors()
                    .stream()
                    .map(error -> error.getField() + ": " + error.getDefaultMessage())
                    .toList();
        } else {
            mensagensErro = List.of("A requisição possui informações inválidas.");
        }

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Erro.builder()
                .codigo(HttpStatus.BAD_REQUEST.value())
                .status(HttpStatus.BAD_REQUEST.name())
                .mensagensErro(mensagensErro)
                .mensagemExcecao(e.getMessage())
                .data(new Date())
                .build());
    }
}
