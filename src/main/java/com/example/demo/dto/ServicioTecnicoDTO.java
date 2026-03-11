package com.example.demo.dto;

import java.time.LocalDateTime;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ServicioTecnicoDTO {

    private Long id;

    private String dispositivo;

    private String problema;

    private String estado;
    private double precio;

    private LocalDateTime fecha;

    private Long clienteId;

}
