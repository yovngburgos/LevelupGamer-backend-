package com.backend.cartapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// @SpringBootApplication indica que esta es la clase principal de mi aplicación Spring Boot.
// Combina varias anotaciones: @Configuration, @EnableAutoConfiguration y @ComponentScan.
// En resumen, le dice a Spring que configure todo automáticamente y que empiece a buscar componentes.
@SpringBootApplication
public class BackendCartappApplication {

    // Método main: es el punto de entrada de la aplicación.
    // Aquí se ejecuta SpringApplication.run, que arranca el servidor embebido (por defecto Tomcat)
    // y levanta toda la aplicación con sus configuraciones.
    public static void main(String[] args) {
        SpringApplication.run(BackendCartappApplication.class, args);
    }
}