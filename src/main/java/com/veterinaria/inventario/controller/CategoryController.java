package com.veterinaria.inventario.controller;

import com.veterinaria.inventario.model.Category;
import com.veterinaria.inventario.repository.CategoryRepository;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryRepository repository;

    public CategoryController(CategoryRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public Flux<Category> getAll() {
        return repository.findAll(); // Devuelve un flujo de datos (Stream)
    }

    @PostMapping
    public Mono<Category> create(@RequestBody Category category) {
        return repository.save(category); // Guarda sin bloquear el hilo
    }
}
