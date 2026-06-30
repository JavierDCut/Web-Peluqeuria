package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.UsuarioDTO;
import com.example.demo.model.Usuario;

public interface UsuarioService {

    void registrarNuevoUsuario(UsuarioDTO usuarioDTO);

    List<Usuario> obtenerTodos();

}