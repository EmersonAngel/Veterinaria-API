package com.veterinaria.inventario.service;

import com.veterinaria.inventario.model.Movement;
import com.veterinaria.inventario.repository.MovementRepository;
import com.veterinaria.inventario.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

@Service
public class MovementService {

    private final ProductRepository productRepository;
    private final MovementRepository movementRepository;

    public MovementService(ProductRepository productRepository, MovementRepository movementRepository) {
        this.productRepository = productRepository;
        this.movementRepository = movementRepository;
    }

    @Transactional // Si algo falla, no se guarda nada (Atomicidad)
    public Mono<Movement> executeMovement(Movement movement) {
        return productRepository.findById(movement.getProductId())
                .flatMap(product -> {
                    // Lógica de stock
                    if (movement.getType().equals("ENTRY")) {
                        product.setStock(product.getStock() + movement.getQuantity());
                    } else if (movement.getType().equals("EXIT")) {
                        if (product.getStock() < movement.getQuantity()) {
                            return Mono.error(new RuntimeException("Stock insuficiente"));
                        }
                        product.setStock(product.getStock() - movement.getQuantity());
                    }

                    // Guardamos el producto actualizado y luego el movimiento
                    return productRepository.save(product)
                            .then(movementRepository.save(movement));
                });
    }
}
