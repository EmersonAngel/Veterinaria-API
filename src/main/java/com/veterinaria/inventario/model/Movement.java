package com.veterinaria.inventario.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Data // Genera Getters, Setters, toString, equals y hashCode
@NoArgsConstructor // Requerido por Spring Data para crear la instancia desde la DB
@AllArgsConstructor // Requerido para que Lombok funcione correctamente con el procesador de anotaciones
@Table("movement")
public class Movement {
    @Id
    private Integer id;
    private Integer productId;
    private String type; // "ENTRY", "EXIT", "ADJUSTMENT"
    private Integer quantity;
    private LocalDateTime date = LocalDateTime.now();
    private String note;
    private String reference;
}