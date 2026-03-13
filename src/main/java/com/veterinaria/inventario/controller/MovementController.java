package com.veterinaria.inventario.controller;

import com.veterinaria.inventario.model.Movement;
import com.veterinaria.inventario.service.MovementService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/movements")
public class MovementController {

    private final MovementService movementService;

    public MovementController(MovementService movementService) {
        this.movementService = movementService;
    }

    // Endpoint para registrar un movimiento (Suma o Resta stock)
    @PostMapping
    public Mono<Movement> create(@RequestBody Movement movement) {
        return movementService.executeMovement(movement);
    }

    // Endpoint para ver el historial de todos los movimientos
    // Nota: Aquí podrías inyectar el repositorio si solo quieres listar
}
