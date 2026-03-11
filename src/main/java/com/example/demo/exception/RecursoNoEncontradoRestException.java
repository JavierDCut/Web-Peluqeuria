package com.example.demo.exception;

public class RecursoNoEncontradoRestException extends RuntimeException {

    public RecursoNoEncontradoRestException(String mensaje) {
        super(mensaje);
    }

}
