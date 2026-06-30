package com.example.demo.model;

import java.time.LocalTime;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "horarios_barberia")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HorarioBarberia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private DiaSemana diaSemana;

    private LocalTime horaApertura;

    private LocalTime horaCierre;

    private LocalTime descansoInicio;

    private LocalTime descansoFin;

    private Boolean abierto;
}
