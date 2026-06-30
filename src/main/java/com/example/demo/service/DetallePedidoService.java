package com.example.demo.service;

import java.util.List;

import com.example.demo.model.DetallePedido;
import com.example.demo.model.Pedido;

public interface DetallePedidoService {

    void agregarProducto(Pedido pedido, Long productoId);

    List<DetallePedido> obtenerDetalles(Pedido pedido);

    Double calcularTotal(Pedido pedido);

    void eliminarProducto(Long detalleId);

    void aumentarCantidad(Long detalleId);

void disminuirCantidad(Long detalleId);

DetallePedido obtenerPorId(Long id);

List<DetallePedido> obtenerPorPedido(Pedido pedido);

}
