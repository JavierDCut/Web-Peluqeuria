package com.example.demo.model;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "dias_cerrados")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DiaCerrado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private LocalDate fecha;


    private String motivo;

}
