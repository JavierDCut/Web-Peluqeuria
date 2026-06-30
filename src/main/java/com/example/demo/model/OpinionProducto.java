package com.example.demo.model;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Data
public class OpinionProducto {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private int puntuacion;


    @Column(length = 500)
    private String comentario;


    private LocalDateTime fecha;



    @ManyToOne
    @JoinColumn(name="usuario_id")
    private Usuario usuario;



    @ManyToOne
    @JoinColumn(name="producto_id")
    private Producto producto;



    @PrePersist
    public void crearFecha(){

        fecha = LocalDateTime.now();

    }

}
