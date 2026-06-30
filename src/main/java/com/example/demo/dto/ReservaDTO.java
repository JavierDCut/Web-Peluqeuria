package com.example.demo.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import com.example.demo.model.TipoServicio;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReservaDTO {

    private Long id;

    private TipoServicio tipoServicio;

    private Long barberoId;

    private LocalDate fecha;

    private LocalTime hora;

}
