package com.example.demo.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.EstadoPedido;
import com.example.demo.model.Pedido;
import com.example.demo.model.Usuario;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    Optional<Pedido> findByUsuarioAndEstado(Usuario usuario, EstadoPedido estado);

    List<Pedido> findByUsuario(Usuario usuario);

    List<Pedido> findByUsuarioAndEstadoNot(Usuario usuario, EstadoPedido estado);

    List<Pedido> findAllByOrderByFechaDesc();
     List<Pedido> findByFechaBetweenAndEstadoNot(
            LocalDateTime inicio,
            LocalDateTime fin,
            EstadoPedido estado
    );

    long countByEstado(EstadoPedido estado);

}