package com.example.demo.controller.mvc;

import com.example.demo.model.HorarioBarberia;
import com.example.demo.service.HorarioBarberiaService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@AllArgsConstructor
public class AdminHorarioController {

    private final HorarioBarberiaService horarioBarberiaService;

    @GetMapping("/admin/horarios")
    public String horarios(Model model) {

        model.addAttribute("horarios", horarioBarberiaService.obtenerTodos());

        return "admin/horarios";
    }

 @PostMapping("/admin/horarios/guardar")
public String guardarHorario(@ModelAttribute HorarioBarberia horario,
                             @RequestParam(required = false) String abierto) {

    horario.setAbierto(abierto != null);

    horarioBarberiaService.guardar(horario);

    return "redirect:/admin/horarios";
}
}