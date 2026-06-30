package com.example.demo.controller.mvc;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


import com.example.demo.model.AusenciaBarbero;
import com.example.demo.service.AusenciaBarberoService;
import com.example.demo.service.BarberoService;

import lombok.AllArgsConstructor;


@Controller
@AllArgsConstructor
public class AdminAusenciasController {


    private final BarberoService barberoService;

    private final AusenciaBarberoService ausenciaService;



    @GetMapping("/admin/ausencias")
    public String verAusencias(Model model){


        model.addAttribute(
                "barberos",
                barberoService.obtenerActivos()
        );


        model.addAttribute(
                "ausencias",
                ausenciaService.obtenerTodas()
        );


        model.addAttribute(
                "ausencia",
                new AusenciaBarbero()
        );


        return "admin/ausencias";

    }




    @PostMapping("/admin/ausencias/guardar")
    public String guardar(
            @ModelAttribute AusenciaBarbero ausencia){


        ausenciaService.guardar(ausencia);


        return "redirect:/admin/ausencias";

    }




    @GetMapping("/admin/ausencias/eliminar/{id}")
    public String eliminar(
            @PathVariable Long id){


        ausenciaService.eliminar(id);


        return "redirect:/admin/ausencias";

    }


}