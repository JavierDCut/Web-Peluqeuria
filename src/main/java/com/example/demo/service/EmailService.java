package com.example.demo.service;

import com.example.demo.model.DetallePedido;
import com.example.demo.model.Pedido;
import com.example.demo.repository.DetallePedidoRepository;
import lombok.AllArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@AllArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;
    private final DetallePedidoRepository detallePedidoRepository;

    public void enviarCorreoPedido(Pedido pedido) {

        List<DetallePedido> detalles = detallePedidoRepository.findByPedido(pedido);

        StringBuilder mensaje = new StringBuilder();

        mensaje.append("Gracias por tu pedido en ELITE BARBER.\n\n");
        mensaje.append("Pedido #").append(pedido.getId()).append("\n");
        mensaje.append("Estado: ").append(pedido.getEstado()).append("\n");
        mensaje.append("Forma de pago: ").append(pedido.getFormaPago()).append("\n");
        mensaje.append("Dirección: ").append(pedido.getDireccionEnvio()).append("\n");
        mensaje.append("Teléfono: ").append(pedido.getTelefono()).append("\n\n");

        mensaje.append("Productos:\n");

        for (DetallePedido detalle : detalles) {
            mensaje.append("- ")
                    .append(detalle.getProducto().getNombre())
                    .append(" x")
                    .append(detalle.getCantidad())
                    .append(" - ")
                    .append(detalle.getPrecioUnitario())
                    .append(" €\n");
        }

        mensaje.append("\nTotal: ").append(pedido.getTotal()).append(" €");

        SimpleMailMessage email = new SimpleMailMessage();
        email.setTo(pedido.getUsuario().getEmail());
        email.setSubject("Confirmación de pedido #" + pedido.getId());
        email.setText(mensaje.toString());

        mailSender.send(email);
    }
}
