package br.com.ebac.biblioteca.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({
            LivroNaoEncontradoException.class,
            AutorNaoEncontradoException.class,
            CategoriaNaoEncontradaException.class
    })
    public ResponseEntity<String> handlerBadRequest(RuntimeException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }

}
