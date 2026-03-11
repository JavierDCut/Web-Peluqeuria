package com.example.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class RestControllerGlobalHandler {

    @ExceptionHandler(CategoriaNoValidaException.class)
    public ResponseEntity<String> badRequest(CategoriaNoValidaException ex) {
        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(ex.getMessage());
            
    }

    @ExceptionHandler(ConflictRestException.class)
    public ResponseEntity<String> conflict(ConflictRestException ex) {
        return ResponseEntity
            .status(HttpStatus.CONFLICT)
            .body(ex.getMessage());

    }

    @ExceptionHandler(RecursoNoEncontradoRestException.class)
    public ResponseEntity<String> error404(RecursoNoEncontradoRestException ex) {
        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(ex.getMessage());
            
    }

}
