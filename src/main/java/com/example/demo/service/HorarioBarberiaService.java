package com.example.demo.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import com.example.demo.model.HorarioBarberia;

public interface HorarioBarberiaService {

    List<HorarioBarberia> obtenerTodos();

    HorarioBarberia obtenerHorarioPorFecha(LocalDate fecha);

    List<LocalTime> generarHorasDisponibles(LocalDate fecha);

    void guardar(HorarioBarberia horario);
}