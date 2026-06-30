package com.example.demo.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.dto.UsuarioDTO;
import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
private final PasswordEncoder passwordEncoder;

    @Override
    public void registrarNuevoUsuario(UsuarioDTO usuarioDTO) {

        Usuario usuario = new Usuario();

        usuario.setNombreCompleto(usuarioDTO.getNombreCompleto());
        usuario.setEmail(usuarioDTO.getEmail());
        usuario.setUsername(usuarioDTO.getUsername());
        usuario.setPassword(
        passwordEncoder.encode(usuarioDTO.getPassword())
        
);
usuario.setRol("ROLE_USER");

        usuarioRepository.save(usuario);
    }
    @Override
public List<Usuario> obtenerTodos() {

    return usuarioRepository.findAll();

}
}
