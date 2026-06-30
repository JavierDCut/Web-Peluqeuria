package com.example.demo.exception;

public class StockInsuficienteException extends AppException {

    public StockInsuficienteException(String producto) {
        super("No hay stock suficiente para " + producto);
    }

}
