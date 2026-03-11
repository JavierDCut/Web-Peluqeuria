package com.example.demo.service;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Pedido;
import com.example.demo.model.PedidoProducto;
import com.example.demo.repository.PedidoProductoRepository;
import com.example.demo.repository.PedidoRepository;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
@Service @AllArgsConstructor
public class PedidoService {
       private final PedidoRepository pedidoRepository;
       private final PedidoProductoRepository pedidoProductoRepository;

  

    public List<Pedido> obtenerPedidos() {
        return pedidoRepository.findAll();
    }
    public Pedido obtenerPedidoPorId(Long id){
    return pedidoRepository.findById(id).orElseThrow();
}

public Pedido guardarPedido(Pedido pedido){

    pedido.setFecha(LocalDateTime.now());

    return pedidoRepository.save(pedido);
}
public List<PedidoProducto> obtenerProductosDePedido(Long id){
    Pedido pedido = pedidoRepository.findById(id).orElseThrow();
    return pedido.getProductos();
}
@Transactional
public void eliminarPedido(Long id){

    pedidoProductoRepository.deleteByPedidoId(id);

    pedidoRepository.deleteById(id);

}
} // class