package com.example.demo.service;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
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
            "• Envio: " + producto + "\n" +
            "• Total pagado: " + total + "€\n\n" +
            "Estamos preparando tu paquete con mucho mimo. En cuanto salga de nuestro almacén, " +
            "te enviaremos otro correo con el número de seguimiento para que sepas cuándo llega.\n\n" +
            "Si tienes cualquier duda con tu pedido, responde directamente a este correo.\n\n" +
            "¡Un saludo,\nEl equipo de la Barbería!");

    javaMailSender.send(mensaje);
}
public void enviarCorreoRecuperacion(String emailDestino, String enlaceRecuperacion) {
    SimpleMailMessage mensaje = new SimpleMailMessage();
    
    mensaje.setTo(emailDestino);
    mensaje.setSubject("Restablecer tu contraseña - Barbería");
    mensaje.setText("¡Hola!\n\n" +
            "Hemos recibido una solicitud para restablecer la contraseña de tu cuenta.\n" +
            "Haz clic en el siguiente enlace para elegir una nueva contraseña:\n\n" +
            enlaceRecuperacion + "\n\n" +
            "Este enlace caducará en 15 minutos.\n" +
            "Si tú no has solicitado este cambio, puedes ignorar este correo de forma segura.\n\n" +
            "Un saludo,\nEl equipo de la Barbería.");

    javaMailSender.send(mensaje);
}
public void enviarCorreoRecordatorio(String para, String nombre, String servicio, String hora, String barbero) {
        try {
            // 1. Creamos un mensaje MimeMessage (necesario para enviar HTML)
            MimeMessage mensaje = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mensaje, true, "UTF-8");

            helper.setTo(para);
            helper.setSubject("💈 ¡Hola " + nombre + ", recuerda tu cita de mañana!");

            // 2. Diseñamos la plantilla HTML Premium con estilos CSS
            String contenidoHtml = ""
                + "<div style='background-color: #121214; font-family: \"Segoe UI\", Helvetica, Arial, sans-serif; padding: 40px 20px; text-align: center; color: #ffffff;'>"
                + "  <div style='max-width: 500px; margin: 0 auto; background-color: #1a1a1e; border: 1px solid #2a2a30; border-radius: 12px; padding: 30px; box-shadow: 0 4px 15px rgba(0,0,0,0.5);'>"
                + "    "
                + "    "
                + "    <h1 style='color: #d4af37; margin-top: 0; font-size: 28px; letter-spacing: 1px; text-transform: uppercase; font-weight: bold;'>ELITE BARBER</h1>"
                + "    <p style='color: #a1a1aa; font-size: 16px; margin-bottom: 25px;'>¡Hola <strong>" + nombre + "</strong>! Pasamos por aquí para recordarte que mañana tienes un hueco reservado con nosotros. ¡No faltes!</p>"
                + "    "
                + "    "
                + "    <div style='background-color: #222227; border-left: 4px solid #d4af37; border-radius: 6px; padding: 20px; text-align: left; margin-bottom: 30px;'>"
                + "      <h3 style='color: #ffffff; margin: 0 0 15px 0; font-size: 18px; border-bottom: 1px solid #33333b; padding-bottom: 5px;'>Detalles de tu Turno</h3>"
                + "      "
                + "      <p style='margin: 6px 0; font-size: 15px; color: #e4e4e7;'>"
                + "        <span style='color: #a1a1aa; font-weight: 500;'>Servicio:</span> " + servicio.replace("_", " ") + ""
                + "      </p>"
                + "      <p style='margin: 6px 0; font-size: 15px; color: #e4e4e7;'>"
                + "        <span style='color: #a1a1aa; font-weight: 500;'>Hora:</span> <strong style='color: #d4af37;'>" + hora + "</strong>"
                + "      </p>"
                + "      <p style='margin: 6px 0; font-size: 15px; color: #e4e4e7;'>"
                + "        <span style='color: #a1a1aa; font-weight: 500;'>Barbero:</span> " + barbero + ""
                + "      </p>"
                + "    </div>"
                + "    "
                + "    "
                + "    <a href='http://localhost:8080/mis-reservas' style='display: inline-block; background-color: #d4af37; color: #121214; font-weight: bold; text-decoration: none; padding: 12px 30px; border-radius: 8px; font-size: 15px; text-transform: uppercase; letter-spacing: 0.5px; transition: background 0.3s;'>"
                + "      Ver mis Reservas"
                + "    </a>"
                + "    "
                + "    "
                + "    <hr style='border: 0; border-top: 1px solid #2a2a30; margin: 30px 0 20px 0;'>"
                + "    <p style='color: #71717a; font-size: 12px; margin: 0;'>"
                + "      Si no puedes asistir, por favor cancela la cita con tiempo desde la web para dejar el hueco libre.<br>"
                + "      © " + java.time.Year.now().getValue() + " Elite Barber. Todos los derechos reservados."
                + "    </p>"
                + "    "
                + "  </div>"
                + "</div>";

            // 3. Pasamos el contenido HTML al helper y enviamos
            helper.setText(contenidoHtml, true); // El true le dice a Spring que procese las etiquetas HTML
            
            javaMailSender.send(mensaje);

        } catch (MessagingException e) {
            // Lanzas una excepción propia o imprimes el error si la conexión SMTP falla
            throw new RuntimeException("Error crítico al estructurar el email de recordatorio: " + e.getMessage(), e);
        }
    }
}