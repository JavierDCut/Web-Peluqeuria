package com.example.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;

import lombok.Setter;

import java.time.LocalDate;

@Entity @Getter @Setter @AllArgsConstructor 
@Table(name = "resenas")
public class Resena {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 1000)
    private String comentario;

    @Column(nullable = false)
    private int puntuacion; // Ejemplo: de 1 a 5 estrellas

    private LocalDate fecha;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario; // El cliente registrado que opina

    // Constructor vacío obligatorio para JPA
    public Resena() {}

    // Getters y Setters...
}
