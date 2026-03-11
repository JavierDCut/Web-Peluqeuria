package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.model.Venta;

public interface VentaRepository extends JpaRepository<Venta,Long>{

@Query("""
SELECT SUM(v.stock)
FROM Venta v
""")
long stockTotal();
}
