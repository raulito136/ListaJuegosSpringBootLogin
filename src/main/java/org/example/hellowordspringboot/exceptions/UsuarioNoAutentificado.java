package org.example.hellowordspringboot.exceptions;

public class UsuarioNoAutentificado extends RuntimeException {
    public UsuarioNoAutentificado(String message) {
        super(message);
    }
}
