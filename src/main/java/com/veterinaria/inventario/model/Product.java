package com.veterinaria.inventario.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Table("product")
public class Product {
    @Id
    private Integer id;
    private String name;
    private String sku;
    private String description;
    private String species;
    private String batch;

    @Column("expiry_date") // <-- Esto es vital para que no busque "expiryDate"
    private LocalDateTime expiryDate;

    private Double price;
    private Integer stock;

    @Column("category_id") // <-- Vital para que no busque "categoryId"
    private Integer categoryId;
}
