package com.veterinaria.inventario.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // Genera Getters, Setters, ToString
@AllArgsConstructor
@NoArgsConstructor
@Table("category") // Reemplaza al model Category de Prisma
public class Category {
    @Id
    private Integer id;
    private String name;
    private String description;
}
