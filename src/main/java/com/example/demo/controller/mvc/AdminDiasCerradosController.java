package com.example.demo.controller.mvc;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.DiaCerrado;
import com.example.demo.service.DiaCerradoService;

import lombok.AllArgsConstructor;


@Controller
@AllArgsConstructor
public class AdminDiasCerradosController {


    private final DiaCerradoService diaCerradoService;



    @GetMapping("/admin/dias-cerrados")
    public String diasCerrados(Model model){


        model.addAttribute(
                "dias",
                diaCerradoService.obtenerTodos()
        );


        model.addAttribute(
                "dia",
                new DiaCerrado()
        );


        return "admin/dias-cerrados";

    }



    @PostMapping("/admin/dias-cerrados/guardar")
    public String guardar(
            @ModelAttribute DiaCerrado dia){


        diaCerradoService.guardar(dia);


        return "redirect:/admin/dias-cerrados";

    }



    @GetMapping("/admin/dias-cerrados/eliminar/{id}")
    public String eliminar(
            @PathVariable Long id){


        diaCerradoService.eliminar(id);


        return "redirect:/admin/dias-cerrados";

    }

}
