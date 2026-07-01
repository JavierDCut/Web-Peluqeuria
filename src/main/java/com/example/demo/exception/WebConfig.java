package com.example.demo.exception;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Paths;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 1. Ruta absoluta de la carpeta de subidas de los usuarios
        String rutaUploads = Paths.get("uploads").toAbsolutePath().toUri().toString();
        
        // 2. Le decimos a Spring que busque en AMBOS sitios bajo el prefijo "/img/"
        registry.addResourceHandler("/img/**")
                .addResourceLocations(rutaUploads, "classpath:/static/img/"); // 👈 ¡Esta es la clave!
    }
}