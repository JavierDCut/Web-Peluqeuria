package com.example.demo.controller.rest;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Cliente;
import com.example.demo.model.Factura;
import com.example.demo.model.ServicioTecnico;
import com.example.demo.repository.ClienteRepository;
import com.example.demo.repository.FacturaRepository;
import com.example.demo.repository.ServicioTecnicoRepository;
import com.example.demo.service.ServicioTecnicoService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/servicios")
@AllArgsConstructor
public class ServicioTecnicoRestController {

    private final ServicioTecnicoService servicioTecnicoService;
    private final ServicioTecnicoRepository servicioTecnicoRepository;
     private final ClienteRepository clienteRepository;
     private final FacturaRepository facturaRepository;

  

    @GetMapping
    public List<ServicioTecnico> obtenerServicios(){
        return servicioTecnicoService.obtenerServicios();
    }


@PutMapping("/{id}/estado")
public ServicioTecnico cambiarEstado(@PathVariable Long id,
                                     @RequestBody Map<String,String> datos){

    ServicioTecnico servicio = servicioTecnicoRepository.findById(id).orElseThrow();

    String estado = datos.get("estado");

    servicio.setEstado(estado);

    if(estado.equals("ENTREGADO")){

        Factura factura = new Factura();

        factura.setCliente(servicio.getCliente());
        factura.setServicio(servicio);
        factura.setFecha(LocalDateTime.now());
        factura.setTotal(servicio.getPrecio()); // ejemplo precio reparación

        facturaRepository.save(factura);

    }

    return servicioTecnicoRepository.save(servicio);

}
@PostMapping
public ServicioTecnico crearServicio(@RequestBody Map<String,Object> datos){

    Long clienteId = Long.valueOf(datos.get("clienteId").toString());

    Cliente cliente = clienteRepository.findById(clienteId).orElseThrow();

    ServicioTecnico servicio = new ServicioTecnico();

    servicio.setCliente(cliente);
    servicio.setDispositivo(datos.get("dispositivo").toString());
    servicio.setProblema(datos.get("problema").toString());
    servicio.setEstado(datos.get("estado").toString());
    servicio.setFecha(LocalDateTime.now());
      Double precio = Double.valueOf(datos.get("precio").toString());
    servicio.setPrecio(precio);
    return servicioTecnicoRepository.save(servicio);

}
@DeleteMapping("/{id}")
public void eliminarServicio(@PathVariable Long id){

servicioTecnicoService.eliminarServicio(id);

}
}