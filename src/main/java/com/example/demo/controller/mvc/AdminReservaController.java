package com.example.demo.controller.mvc;

import com.example.demo.model.Reserva;
import com.example.demo.repository.ReservaRepository;
import com.example.demo.service.BarberoService;
import com.example.demo.service.ReservaService;
import lombok.AllArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@AllArgsConstructor
public class AdminReservaController {

    private final ReservaService reservaService;
    private final BarberoService barberoService;
    private final ReservaRepository reservaRepository;

    @GetMapping("/admin/reservas")
    public String reservas(@RequestParam(value = "fecha", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
             Model model) {
                List<Reserva> listaReservas;
// Si el administrador ha seleccionado una fecha, filtramos en MySQL
        if (fecha != null) {
            listaReservas = reservaRepository.findByFecha(fecha);
            model.addAttribute("fechaSeleccionada", fecha); // Lo devolvemos para que se quede marcado en el input calendar
        } else {
            // Si no, cargamos todo el histórico completo
            listaReservas = reservaRepository.findAll();
        }
     model.addAttribute("reservas", listaReservas);

        return "admin/reservas";
    }
@GetMapping("/admin/reservas/{id}")
public String detalleReserva(@PathVariable Long id, Model model) {

    Reserva reserva = reservaService.obtenerPorId(id);

    model.addAttribute("reserva", reserva);
    model.addAttribute("barberos", barberoService.obtenerActivos());

    model.addAttribute("horas", List.of(
            LocalTime.of(9,0),
            LocalTime.of(9,30),
            LocalTime.of(10,0),
            LocalTime.of(10,30),
            LocalTime.of(11,0),
            LocalTime.of(11,30),
            LocalTime.of(12,0),
            LocalTime.of(12,30),
            LocalTime.of(13,0),
            LocalTime.of(16,0),
            LocalTime.of(16,30),
            LocalTime.of(17,0),
            LocalTime.of(17,30),
            LocalTime.of(18,0),
            LocalTime.of(18,30),
            LocalTime.of(19,0)
    ));

    return "admin/detalleReserva";
}

@GetMapping("/admin/reservas/cancelar/{id}")
public String cancelarReserva(@PathVariable Long id) {

    reservaService.cancelarReserva(id);

    return "redirect:/admin/reservas";
}
@PostMapping("/admin/reservas/editar")
public String editarReserva(@RequestParam Long reservaId,
                            @RequestParam Long barberoId,
                            @RequestParam LocalDate fecha,
                            @RequestParam LocalTime hora,
                            RedirectAttributes redirectAttributes) {

    boolean actualizada = reservaService.actualizarReserva(
            reservaId,
            barberoId,
            fecha,
            hora
    );

    if (!actualizada) {
        redirectAttributes.addFlashAttribute(
                "error",
                "❌ No se puede guardar el cambio. Esa hora ya está ocupada o la reserva está cancelada."
        );

        return "redirect:/admin/reservas/" + reservaId;
    }

    redirectAttributes.addFlashAttribute(
            "exito",
            "✅ Reserva actualizada correctamente."
    );

    return "redirect:/admin/reservas/" + reservaId;
}

}