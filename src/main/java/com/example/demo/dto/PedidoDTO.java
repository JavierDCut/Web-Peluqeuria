package com.example.demo.dto;
import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class PedidoDTO {

    private Long id;
    private LocalDateTime fecha;

    private Double total;
    private Long clienteId;
    private List<Long> productos;

}