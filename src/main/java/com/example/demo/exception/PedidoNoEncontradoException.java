package com.example.demo.exception;

public class PedidoNoEncontradoException extends AppException {

    public PedidoNoEncontradoException() {
        super("Pedido no encontrado");
    }

}