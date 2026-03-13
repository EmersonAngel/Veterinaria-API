package com.veterinaria.inventario;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication // Esta anotación activa la configuración automática de Spring
public class InventarioApplication {

    public static void main(String[] args) {
        // Este es el punto de entrada que lanza el servidor Netty (reactivo)
        SpringApplication.run(InventarioApplication.class, args);
    }
}
