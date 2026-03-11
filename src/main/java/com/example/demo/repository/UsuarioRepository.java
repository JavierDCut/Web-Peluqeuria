package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Usuario;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Encontrar usuario mediante el username

    public Optional<Usuario> findByUsername(String username);

    // Comprobar si un usuario existe por username:

    public Boolean existsByUsername(String username);

}
