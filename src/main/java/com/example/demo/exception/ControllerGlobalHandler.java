package com.example.demo.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;


@ControllerAdvice
public class ControllerGlobalHandler {

    // Excepción en caso de conflicto en el programa:

    @ExceptionHandler(ConflictException.class)
    public String error409(Model model, ConflictException ex) {
        model.addAttribute("mensaje", ex.getMessage());
        return "errores/409";

    }

    // Excepción en caso de no encontrar valor

    @ExceptionHandler(RecursoNoEncontradoException.class)
    public String erro404(Model model, RecursoNoEncontradoException ex) {
        model.addAttribute("mensaje", ex.getMessage());
        return "errores/404";
    }

}
