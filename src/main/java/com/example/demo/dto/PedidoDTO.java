package com.example.demo.dto;

import java.time.LocalDateTime;

import com.example.demo.model.EstadoPedido;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PedidoDTO {

    private Long id;

    private LocalDateTime fecha;

    private EstadoPedido estado;

}