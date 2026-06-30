package com.example.demo.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.CheckoutDTO;
import com.example.demo.exception.AppException;
import com.example.demo.exception.PedidoNoEncontradoException;
import com.example.demo.model.DetallePedido;
import com.example.demo.model.EstadoPedido;
import com.example.demo.model.FormaPago;
import com.example.demo.model.Pedido;
import com.example.demo.model.Producto;
import com.example.demo.model.Usuario;
import com.example.demo.repository.DetallePedidoRepository;
import com.example.demo.repository.PedidoRepository;
import com.example.demo.repository.ProductoRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ProductoRepository productoRepository;
    private final DetallePedidoRepository detallePedidoRepository;

    @Override
    public Pedido obtenerPedidoBorrador(Usuario usuario) {

        return pedidoRepository.findByUsuarioAndEstado(usuario, EstadoPedido.BORRADOR)
                .orElseGet(() -> crearPedido(usuario));
    }

    @Override
    public Pedido crearPedido(Usuario usuario) {

        Pedido pedido = new Pedido();

        pedido.setUsuario(usuario);
        pedido.setEstado(EstadoPedido.BORRADOR);
        pedido.setFecha(LocalDateTime.now());

        return pedidoRepository.save(pedido);
    }

    @Override
    public List<Pedido> obtenerPedidosUsuario(Usuario usuario) {
        return pedidoRepository.findByUsuario(usuario);
    }

    @Override
    public void guardar(Pedido pedido) {
        pedidoRepository.save(pedido);
    }
   @Override
public void finalizarCompra(Pedido pedido, CheckoutDTO checkoutDTO) {

    List<DetallePedido> detalles = detallePedidoRepository.findByPedido(pedido);

    if (detalles.isEmpty()) {
        throw new RuntimeException("El carrito está vacío");
    }

    double total = 0;

    for (DetallePedido detalle : detalles) {

        Producto producto = detalle.getProducto();

        if (producto.getStock() < detalle.getCantidad()) {
            throw new RuntimeException("No hay stock suficiente para: " + producto.getNombre());
        }

        total += detalle.getCantidad() * detalle.getPrecioUnitario();
    }

    for (DetallePedido detalle : detalles) {

        Producto producto = detalle.getProducto();

        producto.setStock(producto.getStock() - detalle.getCantidad());

        productoRepository.save(producto);
    }

    pedido.setTotal(total);
    if (checkoutDTO.getFormaPago() == FormaPago.BIZUM) {
    pedido.setEstado(EstadoPedido.PENDIENTE_PAGO);
} else {
    pedido.setEstado(EstadoPedido.PAGADO);
}
    pedido.setFecha(LocalDateTime.now());
    pedido.setDireccionEnvio(checkoutDTO.getDireccionEnvio());
pedido.setTelefono(checkoutDTO.getTelefono());
pedido.setCodigoPostal(checkoutDTO.getCodigoPostal());
pedido.setFormaPago(checkoutDTO.getFormaPago());


pedidoRepository.save(pedido);

  

}
@Override
public List<Pedido> obtenerPedidosFinalizadosUsuario(Usuario usuario) {
    return pedidoRepository.findByUsuarioAndEstadoNot(usuario, EstadoPedido.BORRADOR);
}

@Override
public Pedido obtenerPorId(Long id) {

    return pedidoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));

}
@Override
public List<Pedido> obtenerTodos() {

    return pedidoRepository.findAllByOrderByFechaDesc();

}
@Override
public void cambiarEstado(Long pedidoId, EstadoPedido estado) {

    Pedido pedido = pedidoRepository.findById(pedidoId)
            .orElseThrow(PedidoNoEncontradoException::new);

    if (pedido.getEstado() == estado) {
        return;
    }

    if (estado == EstadoPedido.BORRADOR ||
        estado == EstadoPedido.PENDIENTE_PAGO) {

        throw new AppException("No se puede asignar ese estado.");
    }

    if (!cambioValido(pedido.getEstado(), estado)) {

        throw new AppException(
                "No se puede cambiar de "
                        + pedido.getEstado()
                        + " a "
                        + estado);

    }

    pedido.setEstado(estado);

    pedidoRepository.save(pedido);
}

private boolean cambioValido(EstadoPedido actual, EstadoPedido nuevo) {

    switch (actual) {
        case PENDIENTE_PAGO:
    return nuevo == EstadoPedido.PAGADO ||
           nuevo == EstadoPedido.CANCELADO;

        case PAGADO:
            return nuevo == EstadoPedido.PREPARANDO ||
                   nuevo == EstadoPedido.CANCELADO;

        case PREPARANDO:
            return nuevo == EstadoPedido.ENVIADO ||
                   nuevo == EstadoPedido.CANCELADO;

        case ENVIADO:
            return nuevo == EstadoPedido.ENTREGADO;

        case ENTREGADO:
        case CANCELADO:
            return false;

        default:
            return false;
    }

}
@Override
public List<EstadoPedido> obtenerEstadosDisponibles(Pedido pedido) {

    List<EstadoPedido> estados = new ArrayList<>();

    switch (pedido.getEstado()) {
        case PENDIENTE_PAGO:
    estados.add(EstadoPedido.PAGADO);
    estados.add(EstadoPedido.CANCELADO);
    break;

        case PAGADO:
            estados.add(EstadoPedido.PREPARANDO);
            estados.add(EstadoPedido.CANCELADO);
            break;

        case PREPARANDO:
            estados.add(EstadoPedido.ENVIADO);
            estados.add(EstadoPedido.CANCELADO);
            break;

        case ENVIADO:
            estados.add(EstadoPedido.ENTREGADO);
            break;

        default:
            break;
    }

    return estados;
}
@Override
public Double ventasHoy() {

    LocalDateTime inicio = LocalDate.now().atStartOfDay();
    LocalDateTime fin = LocalDate.now().plusDays(1).atStartOfDay();

    return pedidoRepository
            .findByFechaBetweenAndEstadoNot(inicio, fin, EstadoPedido.BORRADOR)
            .stream()
            .mapToDouble(p -> p.getTotal() != null ? p.getTotal() : 0)
            .sum();
}

@Override
public Double ventasMes() {

    LocalDate hoy = LocalDate.now();

    LocalDateTime inicio = hoy.withDayOfMonth(1).atStartOfDay();
    LocalDateTime fin = hoy.plusMonths(1).withDayOfMonth(1).atStartOfDay();

    return pedidoRepository
            .findByFechaBetweenAndEstadoNot(inicio, fin, EstadoPedido.BORRADOR)
            .stream()
            .mapToDouble(p -> p.getTotal() != null ? p.getTotal() : 0)
            .sum();
}

@Override
public Long pedidosPendientes() {
    return pedidoRepository.countByEstado(EstadoPedido.PAGADO)
            + pedidoRepository.countByEstado(EstadoPedido.PREPARANDO);
}
}
