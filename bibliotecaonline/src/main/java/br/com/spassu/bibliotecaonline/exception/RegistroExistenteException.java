package br.com.spassu.bibliotecaonline.exception;

public class RegistroExistenteException extends RuntimeException {

    public RegistroExistenteException(String message) {
        super(message);
    }
}
