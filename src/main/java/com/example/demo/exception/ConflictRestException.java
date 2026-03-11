package com.example.demo.exception;

public class ConflictRestException extends RuntimeException {

    public ConflictRestException(String mensaje) {
        super(mensaje);
    }

}
