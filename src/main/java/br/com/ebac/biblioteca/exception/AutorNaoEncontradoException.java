package br.com.ebac.biblioteca.exception;

public class AutorNaoEncontradoException extends RuntimeException {
    public AutorNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
