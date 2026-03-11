package com.example.demo.controller.rest;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Cliente;
import com.example.demo.model.EstadoPedido;
import com.example.demo.model.Factura;
import com.example.demo.model.Pedido;
import com.example.demo.model.PedidoProducto;
import com.example.demo.model.Venta;
import com.example.demo.repository.ClienteRepository;
import com.example.demo.repository.FacturaRepository;
import com.example.demo.repository.PedidoProductoRepository;
import com.example.demo.repository.PedidoRepository;
import com.example.demo.repository.VentaRepository;
import com.example.demo.service.PedidoService;

import lombok.AllArgsConstructor;

@RestController @AllArgsConstructor
public class PedidoRestController {

    private final PedidoService pedidoService;
    private final PedidoRepository pedidoRepository;
    private final VentaRepository ventaRepository;
    private final PedidoProductoRepository pedidoProductoRepository;
    private final ClienteRepository clienteRepository;
    private final FacturaRepository facturaRepository;

 
// Aqui obtenemos el JSON de los pedidos.
    @GetMapping("/api/pedidos")
    public List<Pedido> obtenerPedidos() {
        return pedidoService.obtenerPedidos();
    }
// Esto sirve para cambiar el estado del pedido entre (Pendiente,Enviado,Entregado)
@PutMapping("/api/pedidos/{id}/estado")
public Pedido cambiarEstado(@PathVariable Long id,
                            @RequestBody Map<String,String> datos){

    Pedido pedido = pedidoRepository.findById(id).orElseThrow();

    EstadoPedido estado = EstadoPedido.valueOf(datos.get("estado"));

    pedido.setEstado(estado);

    pedidoRepository.save(pedido);


    // crear factura si el pedido se entrega
    if(estado == EstadoPedido.ENTREGADO){

        Factura factura = new Factura();
         factura.setCliente(pedido.getCliente());
        factura.setFecha(LocalDateTime.now());
        factura.setTotal(pedido.getTotal());
        factura.setPedido(pedido);

        facturaRepository.save(factura);

    }

    return pedido;
}
// esto hace que el carrito envie la suma de los productos al pedido.
@PostMapping("/api/pedidos/crear")
public Pedido crearPedido(@RequestBody Map<String,Object> datos){

    Long clienteId = Long.valueOf(datos.get("clienteId").toString());

    List<Map<String,Object>> productos =
            (List<Map<String,Object>>) datos.get("productos");


    // 1️⃣ Comprobar que todos los productos tienen stock
    for(Map<String,Object> p : productos){

        Long productoId = Long.valueOf(p.get("id").toString());

        Venta producto = ventaRepository.findById(productoId).orElseThrow();

        if(producto.getStock() <= 0){
            throw new RuntimeException("Producto sin stock");
        }
    }


    // 2️⃣ Obtener cliente
    Cliente cliente = clienteRepository.findById(clienteId).orElseThrow();


    // 3️⃣ Crear pedido
    Pedido pedido = new Pedido();
    pedido.setFecha(LocalDateTime.now());
    pedido.setEstado(EstadoPedido.PENDIENTE);
    pedido.setCliente(cliente);

    Pedido pedidoGuardado = pedidoRepository.save(pedido);


    double total = 0;


    // 4️⃣ Guardar productos del pedido y actualizar stock
    for(Map<String,Object> p : productos){

        Long productoId = Long.valueOf(p.get("id").toString());

        Venta producto = ventaRepository.findById(productoId).orElseThrow();

        // bajar stock
        producto.setStock(producto.getStock() - 1);
        ventaRepository.save(producto);

        PedidoProducto pp = new PedidoProducto();
        pp.setPedido(pedidoGuardado);
        pp.setProducto(producto);
        pp.setCantidad(1);

        pedidoProductoRepository.save(pp);

        total += producto.getPrecio();
    }


    // 5️⃣ Actualizar total del pedido
    pedidoGuardado.setTotal(total);

    return pedidoRepository.save(pedidoGuardado);
}
// aqui realizamos la busqueda de un pedido para mostrar sus productos
@GetMapping("/api/pedidos/{id}/productos")
public List<PedidoProducto> obtenerProductosPedido(@PathVariable Long id){
    return pedidoService.obtenerProductosDePedido(id);
}

@DeleteMapping("/api/pedidos/{id}")
public void eliminarPedido(@PathVariable Long id){
    pedidoService.eliminarPedido(id);
}
}
