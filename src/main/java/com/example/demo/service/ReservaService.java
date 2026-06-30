package com.example.demo.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import com.example.demo.dto.ReservaDTO;
import com.example.demo.model.Reserva;
import com.example.demo.model.Usuario;

public interface ReservaService {

    void guardarReserva(ReservaDTO reservaDTO, Usuario usuario);

    List<Reserva> obtenerReservasUsuario(Usuario usuario);

    List<Reserva> obtenerTodas();

    boolean horarioDisponible(Long barberoId,
                              LocalDate fecha,
                              LocalTime hora);
List<Reserva> obtenerReservasBarbero(Long barberoId,
                                     LocalDate fecha);
 
                                     
   Reserva obtenerPorId(Long id);

void cancelarReserva(Long id);

boolean actualizarReserva(Long reservaId,
                       Long barberoId,
                       LocalDate fecha,
                       LocalTime hora);
}
