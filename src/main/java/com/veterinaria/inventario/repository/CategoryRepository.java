package com.veterinaria.inventario.repository;

import com.veterinaria.inventario.model.Category;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
// Esto nos da métodos como save(), findAll(), findById() de forma reactiva
public interface CategoryRepository extends ReactiveCrudRepository<Category, Integer> {
}
