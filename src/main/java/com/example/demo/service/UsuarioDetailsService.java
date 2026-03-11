package com.example.demo.service;

import java.util.Optional;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;
import com.example.demo.exception.UsernameNotFoundException;
import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;

@Service
public class UsuarioDetailsService implements UserDetailsService {

    // Inyección de dependencias:

    private final UsuarioRepository usuarioRepository;
    public UsuarioDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    // Cargar usuario mediante el nombre de usuario:

    @Override
    public UserDetails loadUserByUsername(String username) {
        Optional<Usuario> uOpt = usuarioRepository.findByUsername(username);
        if(uOpt.isEmpty()) throw new UsernameNotFoundException("No se ha encontrado el usuario con username: " + username + ", en la base de datos.");
        Usuario usuario = uOpt.get();
        return User.withUsername(username)
            .password(usuario.getPassword())
            .build();

    }

}
