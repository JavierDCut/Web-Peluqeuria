package com.example.demo.repository;

import com.example.demo.model.Resena;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResenaRepository extends JpaRepository<Resena, Long> {
    // Aquí puedes añadir métodos en el futuro si quieres filtrar opiniones
}
