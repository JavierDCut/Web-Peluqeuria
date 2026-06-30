package com.example.demo.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.OpinionProducto;


public interface OpinionProductoRepository 
        extends JpaRepository<OpinionProducto, Long>{


    List<OpinionProducto> findByProductoId(Long productoId);


}
