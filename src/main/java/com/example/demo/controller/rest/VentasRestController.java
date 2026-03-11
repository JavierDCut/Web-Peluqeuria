package com.example.demo.controller.rest;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Venta;
import com.example.demo.repository.VentaRepository;
import com.example.demo.service.VentaService;

import lombok.AllArgsConstructor;



@RestController @AllArgsConstructor
public class VentasRestController {
  private final VentaService ventaService;
  private final VentaRepository ventaRepository;

    

    @GetMapping("/api/ventas")
    public List<Venta> obtenerVentas(){
        return ventaService.obtenerVentas();
    }
    @PutMapping("/api/ventas/{id}/stock")
public Venta aumentarStock(@PathVariable Long id,
                           @RequestBody Map<String,Integer> datos){

    Venta producto = ventaRepository.findById(id).orElseThrow();

    Integer cantidad = datos.get("cantidad");

    producto.setStock(producto.getStock() + cantidad);

    return ventaRepository.save(producto);
}
}
