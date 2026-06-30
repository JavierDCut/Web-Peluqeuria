package com.example.demo.exception;

public class CarritoVacioException extends AppException {

    public CarritoVacioException() {
        super("El carrito está vacío");
    }

}
