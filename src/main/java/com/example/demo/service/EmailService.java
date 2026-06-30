package com.example.demo.service;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;

@Service @AllArgsConstructor
public class EmailService {

    // 1. Añadimos 'final' para que sea inmutable y obligatoria
    private final JavaMailSender javaMailSender;

    public void enviarCorreoBienvenida(String emailDestino, String nombreUsuario) {
        SimpleMailMessage mensaje = new SimpleMailMessage();
        
        mensaje.setTo(emailDestino);
        mensaje.setSubject("¡Bienvenido a la Barbería!");
        mensaje.setText("¡Hola, " + nombreUsuario + "!\n\n" +
                "Gracias por registrarte en nuestra Web de Barbería. " +
                "A partir de ahora podrás gestionar tus citas y compras de la forma más cómoda.\n\n" +
                "¡Te esperamos pronto para tu próximo corte!\n\n" +
                "Un saludo,\nEl equipo de la Barbería.");

        javaMailSender.send(mensaje);
    }
    public void enviarCorreoConfirmacionCita(String emailDestino, String nombreUsuario, String servicio, String fechaHora) {
    SimpleMailMessage mensaje = new SimpleMailMessage();
    
    mensaje.setTo(emailDestino);
    mensaje.setSubject("Confirmación de tu Cita - Barbería");
    mensaje.setText("¡Hola, " + nombreUsuario + "!\n\n" +
            "Te confirmamos que tu reserva se ha realizado con éxito.\n\n" +
            "📋 Detalles de la cita:\n" +
            "• Servicio: " + servicio + "\n" +
            "• Fecha y Hora: " + fechaHora + "\n\n" +
            "Recuerda llegar 5 minutos antes. Si necesitas cancelar o modificar tu cita, " +
            "puedes mandarnos un whatsApp al  612 345 678.\n\n" +
            "¡Gracias por confiar en nosotros!\n" +
            "El equipo de la Barbería.");

    javaMailSender.send(mensaje);
}
public void enviarCorreoConfirmacionCompra(String emailDestino, String nombreUsuario, String producto, double total, String numeroPedido) {
    SimpleMailMessage mensaje = new SimpleMailMessage();
    
    mensaje.setTo(emailDestino);
    mensaje.setSubject("Confirmación de tu Compra - Barbería (Pedido #" + numeroPedido + ")");
    mensaje.setText("¡Hola, " + nombreUsuario + "!\n\n" +
            "¡Muchas gracias por tu compra en nuestra tienda online!\n\n" +
            "📦 Resumen de tu pedido:\n" +
            "• Número de pedido: #" + numeroPedido + "\n" +
            "• Producto/s: " + producto + "\n" +
            "• Total pagado: " + total + "€\n\n" +
            "Estamos preparando tu paquete con mucho mimo. En cuanto salga de nuestro almacén, " +
            "te enviaremos otro correo con el número de seguimiento para que sepas cuándo llega.\n\n" +
            "Si tienes cualquier duda con tu pedido, responde directamente a este correo.\n\n" +
            "¡Un saludo,\nEl equipo de la Barbería!");

    javaMailSender.send(mensaje);
}
}