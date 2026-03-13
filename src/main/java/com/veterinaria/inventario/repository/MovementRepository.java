package com.veterinaria.inventario.repository;

import com.veterinaria.inventario.model.Movement;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MovementRepository extends ReactiveCrudRepository<Movement, Integer> {
    // Al heredar de ReactiveCrudRepository, ya tenemos save(), findById(), etc. de forma reactiva
}
