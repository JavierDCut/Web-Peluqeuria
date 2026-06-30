package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.DetallePedido;
import com.example.demo.model.Pedido;
import com.example.demo.model.Producto;
import com.example.demo.repository.DetallePedidoRepository;
import com.example.demo.repository.ProductoRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class DetallePedidoServiceImpl implements DetallePedidoService {

    private final DetallePedidoRepository detallePedidoRepository;
    private final ProductoRepository productoRepository;

    @Override
    public void agregarProducto(Pedido pedido, Long productoId) {

        Producto producto = productoRepository.findById(productoId)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        DetallePedido detalle = detallePedidoRepository
                .findByPedidoAndProducto(pedido, producto)
                .orElse(null);

        if (detalle != null) {

            detalle.setCantidad(detalle.getCantidad() + 1);

        } else {

            detalle = new DetallePedido();

            detalle.setPedido(pedido);
            detalle.setProducto(producto);
            detalle.setCantidad(1);
            detalle.setPrecioUnitario(producto.getPrecio());

        }

        detallePedidoRepository.save(detalle);
    }

    @Override
    public List<DetallePedido> obtenerDetalles(Pedido pedido) {
        return detallePedidoRepository.findByPedido(pedido);
    }

    @Override
    public Double calcularTotal(Pedido pedido) {

        return detallePedidoRepository.findByPedido(pedido)
                .stream()
                .mapToDouble(d -> d.getCantidad() * d.getPrecioUnitario())
                .sum();
    }

    @Override
    public void eliminarProducto(Long detalleId) {

        detallePedidoRepository.deleteById(detalleId);

    }
@Override
public void aumentarCantidad(Long detalleId) {

    DetallePedido detalle = detallePedidoRepository.findById(detalleId)
            .orElseThrow(() -> new RuntimeException("Detalle no encontrado"));

    // Comprobar que no se supera el stock
   if (detalle.getCantidad() >= detalle.getProducto().getStock()) {
    return;
}

    detalle.setCantidad(detalle.getCantidad() + 1);

    detallePedidoRepository.save(detalle);
}
@Override
public void disminuirCantidad(Long detalleId) {

    DetallePedido detalle = detallePedidoRepository.findById(detalleId)
            .orElseThrow(() -> new RuntimeException("Detalle no encontrado"));

    if(detalle.getCantidad() > 1){

        detalle.setCantidad(detalle.getCantidad() - 1);

        detallePedidoRepository.save(detalle);

    }else{

        detallePedidoRepository.delete(detalle);

    }

}

@Override
public DetallePedido obtenerPorId(Long id) {

    return detallePedidoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Detalle no encontrado"));

}
@Override
public List<DetallePedido> obtenerPorPedido(Pedido pedido) {
    return detallePedidoRepository.findByPedido(pedido);
}


}
