package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.ServicioTecnico;
import com.example.demo.repository.ServicioTecnicoRepository;

import lombok.AllArgsConstructor;
@AllArgsConstructor
@Service
public class ServicioTecnicoService {
    private final ServicioTecnicoRepository servicioTecnicoRepository;
  public List<ServicioTecnico> obtenerServicios(){
        return servicioTecnicoRepository.findAll();
    }

    public ServicioTecnico guardarServicio(ServicioTecnico servicio){
        return servicioTecnicoRepository.save(servicio);
    }

    public void eliminarServicio(Long id){
        servicioTecnicoRepository.deleteById(id);
    }
    
}
