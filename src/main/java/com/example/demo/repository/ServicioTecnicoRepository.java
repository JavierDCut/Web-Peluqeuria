package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.model.ServicioTecnico;

public interface ServicioTecnicoRepository extends JpaRepository<ServicioTecnico,Long>{
@Query("""
SELECT COUNT(s)
FROM ServicioTecnico s
WHERE s.estado = 'PENDIENTE'
""")
long contarReparaciones();
}
