package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.PedidoProducto;

public interface PedidoProductoRepository extends JpaRepository<PedidoProducto,Long>{
 void deleteByPedidoId(Long pedidoId);
}
