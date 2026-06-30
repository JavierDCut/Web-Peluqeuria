package com.example.demo.dto;

import com.example.demo.model.FormaPago;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CheckoutDTO {

    private String direccionEnvio;

    private String telefono;

    private String codigoPostal;

    private FormaPago formaPago;

}