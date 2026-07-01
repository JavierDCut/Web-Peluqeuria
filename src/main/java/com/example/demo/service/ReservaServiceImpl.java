package com.example.demo.service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.ReservaDTO;
import com.example.demo.model.Barbero;
import com.example.demo.model.Reserva;
import com.example.demo.model.TipoServicio;
import com.example.demo.model.Usuario;
import com.example.demo.repository.BarberoRepository;
import com.example.demo.repository.ReservaRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ReservaServiceImpl implements ReservaService {

    private final ReservaRepository reservaRepository;
    private final BarberoRepository barberoRepository;
    private final VacacionBarberoService vacacionBarberoService;
    private final DiaCerradoService diaCerradoService;
    private final AusenciaBarberoService ausenciaBarberoService;
 

   

    @Override
    public List<Reserva> obtenerReservasUsuario(Usuario usuario) {

        return reservaRepository.findByUsuario(usuario);

    }

    @Override
    public List<Reserva> obtenerTodas() {

        return reservaRepository.findAll();

    }

    @Override
    public boolean horarioDisponible(Long barberoId,
                                     LocalDate fecha,
                                     LocalTime hora) {

        Barbero barbero = barberoRepository.findById(barberoId)
                .orElseThrow();

        return !reservaRepository.existsByBarberoAndFechaAndHora(
                barbero,
                fecha,
                hora
        );

    }
@Override
public void guardarReserva(ReservaDTO reservaDTO, Usuario usuario) {

    Barbero barbero = barberoRepository.findById(reservaDTO.getBarberoId())
            .orElseThrow(() -> new RuntimeException("Barbero no encontrado"));
            if (diaCerradoService.estaCerrado(reservaDTO.getFecha())) {

    throw new RuntimeException(
        "La barbería permanece cerrada ese día"
    );

}
if(ausenciaBarberoService.noTrabajaEseDia(
        barbero,
        reservaDTO.getFecha())){


    throw new RuntimeException(
        "El barbero no trabaja ese día"
    );

}
            if (vacacionBarberoService.estaDeVacaciones(
        barbero,
        reservaDTO.getFecha())) {

    throw new RuntimeException(
        "El barbero no está disponible ese día porque está de vacaciones"
    );
}
if(reservaDTO.getFecha().isBefore(LocalDate.now())) {

        throw new RuntimeException(
                "No puedes reservar una fecha pasada"
        );

    }


if (reservaDTO.getFecha().getDayOfWeek() == DayOfWeek.SUNDAY) {
    throw new RuntimeException("La barbería permanece cerrada los domingos");
}

    boolean ocupada = reservaRepository.existsByBarberoAndFechaAndHora(
        barbero,
        reservaDTO.getFecha(),
        reservaDTO.getHora()
);

if (ocupada) {
    throw new RuntimeException("Esa hora ya está ocupada");
}

if (reservaDTO.getTipoServicio() == TipoServicio.PELO_BARBA) {

    LocalTime siguienteHora = reservaDTO.getHora().plusMinutes(30);

    boolean siguienteOcupada = reservaRepository.existsByBarberoAndFechaAndHora(
            barbero,
            reservaDTO.getFecha(),
            siguienteHora
    );

    if (siguienteOcupada) {
        throw new RuntimeException("No hay suficiente tiempo disponible para Pelo + Barba");
    }
}

    Reserva reserva = new Reserva();

    reserva.setTipoServicio(reservaDTO.getTipoServicio());
    reserva.setBarbero(barbero);
    reserva.setUsuario(usuario);
    reserva.setFecha(reservaDTO.getFecha());
    reserva.setHora(reservaDTO.getHora());
    reserva.setEstado("CONFIRMADA");

    reservaRepository.save(reserva);
}
@Override
public List<Reserva> obtenerReservasBarbero(Long barberoId,
                                            LocalDate fecha) {

    Barbero barbero = barberoRepository.findById(barberoId)
            .orElseThrow();

    return reservaRepository.findByBarberoAndFecha(barbero, fecha);

}
@Override
public Reserva obtenerPorId(Long id) {
    return reservaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));
}

@Override
public void cancelarReserva(Long id) {

    Reserva reserva = reservaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));

    reserva.setEstado("CANCELADA");

    reservaRepository.save(reserva);
}
@Override
public boolean actualizarReserva(Long reservaId,
                                 Long barberoId,
                                 LocalDate fecha,
                                 LocalTime hora) {

    Reserva reserva = reservaRepository.findById(reservaId)
            .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));

    if ("CANCELADA".equals(reserva.getEstado())) {
        return false;
    }

    Barbero barbero = barberoRepository.findById(barberoId)
            .orElseThrow(() -> new RuntimeException("Barbero no encontrado"));

    boolean ocupada = reservaRepository.findByBarberoAndFecha(barbero, fecha)
            .stream()
            .anyMatch(r -> !r.getId().equals(reservaId)
                    && r.getHora().equals(hora));

    if (ocupada) {
        return false;
    }

    reserva.setBarbero(barbero);
    reserva.setFecha(fecha);
    reserva.setHora(hora);

    reservaRepository.save(reserva);

    return true;
}


}
