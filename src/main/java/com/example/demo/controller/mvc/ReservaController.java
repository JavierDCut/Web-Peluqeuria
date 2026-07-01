package com.example.demo.controller.mvc;

import java.security.Principal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.dto.ReservaDTO;
import com.example.demo.dto.UsuarioDTO;
import com.example.demo.model.Barbero;
import com.example.demo.model.Reserva;
import com.example.demo.model.TipoServicio;
import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;
import com.example.demo.service.AusenciaBarberoService;
import com.example.demo.service.BarberoService;
import com.example.demo.service.DiaCerradoService;
import com.example.demo.service.EmailService;
import com.example.demo.service.HorarioBarberiaService;
import com.example.demo.service.ReservaService;
import com.example.demo.service.VacacionBarberoService;

import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
public class ReservaController {

    private final BarberoService barberoService;
    private final ReservaService reservaService;
    private final UsuarioRepository usuarioRepository;
    private final HorarioBarberiaService horarioBarberiaService;
    private final DiaCerradoService diaCerradoService;
    private final AusenciaBarberoService ausenciaBarberoService;
    private final VacacionBarberoService vacacionBarberoService;
    private final EmailService emailService;

    @GetMapping("/reservas/barberos/{tipo}")
    public String elegirBarbero(@PathVariable TipoServicio tipo, Model model) {

        model.addAttribute("tipoServicio", tipo);
        model.addAttribute("barberos", barberoService.obtenerActivos());

        return "reservas/barberos";
    }

 @GetMapping("/reservas/calendario/{barberoId}/{tipo}")
public String calendario(@PathVariable Long barberoId,
                         @PathVariable TipoServicio tipo,
                         @RequestParam(required = false) LocalDate fecha,
                         Model model) {


    Barbero barbero = barberoService.obtenerPorId(barberoId);


    ReservaDTO reserva = new ReservaDTO();

    reserva.setBarberoId(barberoId);
    reserva.setTipoServicio(tipo);



    model.addAttribute("barbero", barbero);
    model.addAttribute("tipoServicio", tipo);
    model.addAttribute("reserva", reserva);



    if(fecha != null){


        reserva.setFecha(fecha);


        // FECHA PASADA

        if(fecha.isBefore(LocalDate.now())){


            model.addAttribute(
                    "cerrado",
                    "No puedes reservar una fecha pasada"
            );


            return "reservas/calendario";

        }



        // DOMINGOS

        if(fecha.getDayOfWeek().getValue() == 7){


            model.addAttribute(
                    "cerrado",
                    "La barbería permanece cerrada los domingos"
            );


            return "reservas/calendario";

        }



        // CIERRES GENERALES ADMIN

        if(diaCerradoService.estaCerrado(fecha)){


            model.addAttribute(
                    "cerrado",
                    "La barbería permanece cerrada ese día"
            );


            return "reservas/calendario";

        }



        // VACACIONES BARBERO

        if(vacacionBarberoService.estaDeVacaciones(
                barbero,
                fecha)){


            model.addAttribute(
                    "cerrado",
                    "El barbero está de vacaciones ese día"
            );


            return "reservas/calendario";

        }



        // AUSENCIA PUNTUAL

        if(ausenciaBarberoService.noTrabajaEseDia(
                barbero,
                fecha)){


            model.addAttribute(
                    "cerrado",
                    "El barbero no trabaja ese día"
            );


            return "reservas/calendario";

        }



        // TODO CORRECTO → MOSTRAR HORAS


        List<LocalTime> horas =
                horarioBarberiaService.generarHorasDisponibles(fecha);



        model.addAttribute(
                "horas",
                horas
        );


    }


    return "reservas/calendario";
}

 @PostMapping("/reservas/guardar")
public String guardarReserva(@ModelAttribute ReservaDTO reservaDTO,
                             Authentication authentication,
                             RedirectAttributes redirectAttributes) { // 👈 Quitamos 'Principal'

    try {
        // Usamos authentication para sacar el usuario de la BD
        Usuario usuario = usuarioRepository.findByEmail(authentication.getName())
                .orElseThrow();

        // 🌟 Aquí es donde el servicio ejecutará el bloqueo pesimista que configuramos antes
        reservaService.guardarReserva(reservaDTO, usuario);

    } catch (RuntimeException e) {
        redirectAttributes.addFlashAttribute(
                "error",
                e.getMessage()
        );

        return "redirect:/reservas/calendario/"
                + reservaDTO.getBarberoId()
                + "/"
                + reservaDTO.getTipoServicio();
    }

    // 2. Disparamos el correo de la cita de forma segura
    try {
        // 🌟 Usamos 'authentication.getName()' en lugar de principal
        String emailCliente = authentication.getName(); 
        String nombreCliente = authentication.getName(); 

        // Convertimos el TipoServicio a texto para el cuerpo del correo
        String servicio = (reservaDTO.getTipoServicio() != null) ? reservaDTO.getTipoServicio().toString() : "Servicio Barbería"; 
        
        // Juntamos la Fecha y la Hora en un texto bonito para el correo
        String fechaHoraFormateada = "Día " + reservaDTO.getFecha() + " a las " + reservaDTO.getHora() + "h";

        // Enviamos el correo
        emailService.enviarCorreoConfirmacionCita(emailCliente, nombreCliente, servicio, fechaHoraFormateada);
        
    } catch (Exception e) {
        System.out.println("Error al enviar el correo de la cita: " + e.getMessage());
    }

    return "redirect:/mis-reservas";
}


    @GetMapping("/mis-reservas")
public String misReservas(Authentication authentication, Model model) {

    Usuario usuario = usuarioRepository.findByEmail(authentication.getName())
            .orElseThrow();

    model.addAttribute("reservas",
            reservaService.obtenerReservasUsuario(usuario));

    return "misReservas";
}
@GetMapping("/reservas/disponibilidad")
public String disponibilidad(@RequestParam Long barberoId,
                             @RequestParam TipoServicio tipo,
                             @RequestParam LocalDate fecha,
                             Model model) {


    Barbero barbero = barberoService.obtenerPorId(barberoId);


    ReservaDTO reserva = new ReservaDTO();

    reserva.setBarberoId(barberoId);
    reserva.setTipoServicio(tipo);
    reserva.setFecha(fecha);



    model.addAttribute("barbero", barbero);
    model.addAttribute("tipoServicio", tipo);
    model.addAttribute("reserva", reserva);
    model.addAttribute("fecha", fecha);



    // FECHA PASADA

    if(fecha.isBefore(LocalDate.now())) {


        model.addAttribute(
                "cerrado",
                "No puedes reservar una fecha pasada"
        );


        return "reservas/calendario";

    }



    // DOMINGOS

    if(fecha.getDayOfWeek().getValue() == 7) {


        model.addAttribute(
                "cerrado",
                "La barbería permanece cerrada los domingos"
        );


        return "reservas/calendario";

    }



    // CIERRE ADMIN

    if(diaCerradoService.estaCerrado(fecha)) {


        model.addAttribute(
                "cerrado",
                "La barbería permanece cerrada ese día"
        );


        return "reservas/calendario";

    }



    // VACACIONES BARBERO

    if(vacacionBarberoService.estaDeVacaciones(
            barbero,
            fecha)) {


        model.addAttribute(
                "cerrado",
                "El barbero está de vacaciones ese día"
        );


        return "reservas/calendario";

    }



    // AUSENCIA BARBERO

    if(ausenciaBarberoService.noTrabajaEseDia(
            barbero,
            fecha)) {


        model.addAttribute(
                "cerrado",
                "El barbero no trabaja ese día"
        );


        return "reservas/calendario";

    }



    // GENERAR HORAS SOLO SI TODO ESTÁ BIEN

    List<LocalTime> horas =
            horarioBarberiaService.generarHorasDisponibles(fecha);



    if(horas.isEmpty()) {


        model.addAttribute(
                "cerrado",
                "No hay horario disponible ese día"
        );


        return "reservas/calendario";

    }



    List<Reserva> reservas =
            reservaService.obtenerReservasBarbero(
                    barberoId,
                    fecha
            );


    List<LocalTime> horasOcupadas =
            new ArrayList<>();


    for(Reserva r : reservas) {


        horasOcupadas.add(r.getHora());


        if(r.getTipoServicio() == TipoServicio.PELO_BARBA) {


            horasOcupadas.add(
                    r.getHora().plusMinutes(30)
            );

        }

    }



    model.addAttribute("horas", horas);
    model.addAttribute("horasOcupadas", horasOcupadas);



    return "reservas/calendario";
}
}