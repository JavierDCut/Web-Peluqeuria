package com.example.demo.controller.rest;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Factura;
import com.example.demo.repository.FacturaRepository;

import lombok.AllArgsConstructor;

@RestController @AllArgsConstructor
@RequestMapping("/api/facturas")
public class FacturaRestController {

  
    private FacturaRepository facturaRepository;

    @GetMapping
    public List<Factura> obtenerFacturas(){
        return facturaRepository.findAll();
    }
@GetMapping("/api/facturas/{id}")
public Factura obtenerFactura(@PathVariable Long id){

    return facturaRepository.findById(id).orElseThrow();

}
}