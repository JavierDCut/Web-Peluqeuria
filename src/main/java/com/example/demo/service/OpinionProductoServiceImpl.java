package com.example.demo.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.OpinionProducto;
import com.example.demo.repository.OpinionProductoRepository;

import lombok.AllArgsConstructor;


@Service
@AllArgsConstructor
public class OpinionProductoServiceImpl 
        implements OpinionProductoService{


    private final OpinionProductoRepository repository;


    @Override
    public void guardar(OpinionProducto opinion){

        repository.save(opinion);

    }


    @Override
    public List<OpinionProducto> obtenerPorProducto(Long id){

        return repository.findByProductoId(id);

    }


}
