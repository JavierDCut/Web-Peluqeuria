package com.example.demo.repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Barbero;
import com.example.demo.model.Reserva;
import com.example.demo.model.Usuario;

public interface ReservaRepository extends JpaRepository<Reserva, Long>{

    List<Reserva> findByUsuario(Usuario usuario);

    List<Reserva> findByBarberoAndFecha(Barbero barbero, LocalDate fecha);

    boolean existsByBarberoAndFechaAndHora(Barbero barbero,
                                           LocalDate fecha,
                                           LocalTime hora);

  

}
