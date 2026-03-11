package com.example.demo.dto;

import java.time.LocalDateTime;

import com.example.demo.model.Cliente;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class FacturaDTO {

    private Long id;

    private LocalDateTime fecha;

    private double total;

    private Long pedidoId;
       private Long servicioId;
    private Cliente cliente;

}
