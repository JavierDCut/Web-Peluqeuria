package com.example.demo.service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.DiaSemana;
import com.example.demo.model.HorarioBarberia;
import com.example.demo.repository.HorarioBarberiaRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class HorarioBarberiaServiceImpl implements HorarioBarberiaService {

    private final HorarioBarberiaRepository horarioBarberiaRepository;

    @Override
    public List<HorarioBarberia> obtenerTodos() {
        return horarioBarberiaRepository.findAll();
    }

    @Override
    public HorarioBarberia obtenerHorarioPorFecha(LocalDate fecha) {

        DiaSemana diaSemana = convertirDia(fecha.getDayOfWeek());

        return horarioBarberiaRepository.findByDiaSemana(diaSemana)
                .orElseThrow(() -> new RuntimeException("No existe horario para ese día"));
    }

    @Override
    public List<LocalTime> generarHorasDisponibles(LocalDate fecha) {

        HorarioBarberia horario = obtenerHorarioPorFecha(fecha);

        List<LocalTime> horas = new ArrayList<>();

        if (!horario.getAbierto()) {
            return horas;
        }

        LocalTime hora = horario.getHoraApertura();

        while (hora.isBefore(horario.getHoraCierre())) {

            boolean enDescanso = false;

            if (horario.getDescansoInicio() != null && horario.getDescansoFin() != null) {
                enDescanso = !hora.isBefore(horario.getDescansoInicio())
                        && hora.isBefore(horario.getDescansoFin());
            }

            if (!enDescanso) {
                horas.add(hora);
            }

            hora = hora.plusMinutes(30);
        }

        return horas;
    }

    @Override
    public void guardar(HorarioBarberia horario) {
        horarioBarberiaRepository.save(horario);
    }

    private DiaSemana convertirDia(DayOfWeek dayOfWeek) {

        switch (dayOfWeek) {
            case MONDAY:
                return DiaSemana.LUNES;
            case TUESDAY:
                return DiaSemana.MARTES;
            case WEDNESDAY:
                return DiaSemana.MIERCOLES;
            case THURSDAY:
                return DiaSemana.JUEVES;
            case FRIDAY:
                return DiaSemana.VIERNES;
            case SATURDAY:
                return DiaSemana.SABADO;
            case SUNDAY:
                return DiaSemana.DOMINGO;
            default:
                throw new RuntimeException("Día no válido");
        }
    }
}
