package com.example.demo.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.dto.UsuarioDTO;
import com.example.demo.exception.ConflictException;
import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;

@Service
public class UsuarioService {

    // Inyección de dependencias:

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    
    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Método para registrar un usuario en la base de datos:

    public void registerNewUser(UsuarioDTO usuarioDTO) {
        if(!usuarioRepository.existsByUsername(usuarioDTO.getUsername())) {
            Usuario usuario = new Usuario();
                usuario.setUsername(usuarioDTO.getUsername());
                usuario.setPassword(passwordEncoder.encode(usuarioDTO.getPassword()));

            // Guardar el usuario dentro de la base de datos:

            usuarioRepository.save(usuario);

        } else {

            // Lanzar excepción en caso de que el usuario ya exista en la base de datos

            throw new ConflictException("El usuario con username: " + usuarioDTO.getUsername() + ", ya existe en la base de datos.");

        } // else
        
    } // registerNewUse

} // class