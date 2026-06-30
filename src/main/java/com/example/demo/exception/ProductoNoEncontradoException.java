package com.example.demo.exception;

public class ProductoNoEncontradoException extends AppException {

    public ProductoNoEncontradoException() {
        super("Producto no encontrado");
    }

}