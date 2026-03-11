package com.example.demo.exception;

public class CategoriaNoValidaException extends RuntimeException {

    public CategoriaNoValidaException(String mensaje) {
        super(mensaje);
    }

}
