package com.example.demo.controller.mvc;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.VacacionBarbero;
import com.example.demo.service.BarberoService;
import com.example.demo.service.VacacionBarberoService;

import lombok.AllArgsConstructor;


@Controller
@AllArgsConstructor
public class AdminVacacionesController {


    private final VacacionBarberoService vacacionService;
    private final BarberoService barberoService;



    @GetMapping("/admin/vacaciones")
    public String vacaciones(Model model){

        model.addAttribute(
                "vacaciones",
                vacacionService.obtenerTodas()
        );


        model.addAttribute(
                "barberos",
                barberoService.obtenerActivos()
        );


        model.addAttribute(
                "vacacion",
                new VacacionBarbero()
        );


        return "admin/vacaciones";
    }



    @PostMapping("/admin/vacaciones/guardar")
    public String guardar(
            @ModelAttribute VacacionBarbero vacacion){

        vacacionService.guardar(vacacion);

        return "redirect:/admin/vacaciones";
    }



    @GetMapping("/admin/vacaciones/eliminar/{id}")
    public String eliminar(
            @PathVariable Long id){

        vacacionService.eliminar(id);

        return "redirect:/admin/vacaciones";
    }

}
