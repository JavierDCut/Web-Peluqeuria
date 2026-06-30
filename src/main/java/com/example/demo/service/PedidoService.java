package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.CheckoutDTO;
import com.example.demo.model.EstadoPedido;
import com.example.demo.model.Pedido;
import com.example.demo.model.Usuario;

public interface PedidoService {

    Pedido obtenerPedidoBorrador(Usuario usuario);

    Pedido crearPedido(Usuario usuario);

    List<Pedido> obtenerPedidosUsuario(Usuario usuario);

    void guardar(Pedido pedido);

    void finalizarCompra(Pedido pedido, CheckoutDTO checkoutDTO);

    List<Pedido> obtenerPedidosFinalizadosUsuario(Usuario usuario);

    Pedido obtenerPorId(Long id);

    List<Pedido> obtenerTodos();

    void cambiarEstado(Long pedidoId, EstadoPedido estado);

    List<EstadoPedido> obtenerEstadosDisponibles(Pedido pedido);

    Double ventasHoy();

Double ventasMes();

Long pedidosPendientes();

}