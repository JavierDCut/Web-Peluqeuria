package com.example.demo.service;


import java.util.List;

import com.example.demo.model.OpinionProducto;


public interface OpinionProductoService {


    void guardar(OpinionProducto opinion);


    List<OpinionProducto> obtenerPorProducto(Long id);


}
