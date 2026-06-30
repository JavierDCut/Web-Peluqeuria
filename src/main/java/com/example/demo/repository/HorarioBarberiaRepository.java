package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.DiaSemana;
import com.example.demo.model.HorarioBarberia;

public interface HorarioBarberiaRepository extends JpaRepository<HorarioBarberia, Long> {

    Optional<HorarioBarberia> findByDiaSemana(DiaSemana diaSemana);

}
