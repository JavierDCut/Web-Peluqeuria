package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Barbero;

public interface BarberoRepository extends JpaRepository<Barbero, Long>{

    List<Barbero> findByActivoTrue();

}
