package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Pedido;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
@Query("SELECT COUNT(p) FROM Pedido p")
long contarVentas();

}
