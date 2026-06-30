package com.example.demo.model;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "vacaciones_barberos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VacacionBarbero {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne
    @JoinColumn(name = "barbero_id")
    private Barbero barbero;


    private LocalDate fechaInicio;


    private LocalDate fechaFin;

}