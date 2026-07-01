package com.example.demo.service;

import com.example.demo.model.Reserva;
import com.example.demo.repository.ReservaRepository;
import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class RecordatorioService {

    private final ReservaRepository reservaRepository;
    private final EmailService emailService;

    // 🌟 SE DISPARA AUTOMÁTICAMENTE TODOS LOS DÍAS A LAS 9:00 AM
    @Scheduled(cron = "0 0 9 * * ?")
    public void enviarRecordatoriosCitasMañana() {
        
        // 1. Calculamos la fecha de mañana
        LocalDate mañana = LocalDate.now().plusDays(1);
        
        System.out.println("--- Iniciando tarea automática de recordatorios para el día: " + mañana + " ---");

        // 2. Buscamos en tu repositorio TODAS las reservas que existan para mañana
        // (Asegúrate de tener este método findByFecha o similar en tu ReservaRepository)
        List<Reserva> reservasDeMañana = reservaRepository.findByFecha(mañana);

        if (reservasDeMañana.isEmpty()) {
            System.out.println("No hay citas reservadas para mañana. Tarea finalizada.");
            return;
        }

        // 3. Recorremos la lista enviando un correo personalizado a cada cliente
        for (Reserva reserva : reservasDeMañana) {
            try {
                String emailCliente = reserva.getUsuario().getEmail();
                String nombreCliente = reserva.getUsuario().getNombreCompleto(); // O el campo que uses para el nombre
                String servicio = reserva.getTipoServicio().toString();
                String horaCita = reserva.getHora().toString() + "h";
                String nombreBarbero = reserva.getBarbero().getNombre();

                // Llamamos a tu emailService (puedes crear un método específico para recordatorios si quieres)
                emailService.enviarCorreoRecordatorio(
                    emailCliente, 
                    nombreCliente, 
                    servicio, 
                    horaCita, 
                    nombreBarbero
                );

                System.out.println("Recordatorio enviado con éxito a: " + emailCliente);

            } catch (Exception e) {
                // Si el correo de un cliente falla (ej: el email no existe), el bucle no se rompe 
                // y continúa enviando los correos a los demás clientes.
                System.err.println("Error al enviar recordatorio de la reserva ID " + reserva.getId() + ": " + e.getMessage());
            }
        }
        
        System.out.println("--- Tarea automática de recordatorios finalizada con éxito ---");
    }
}