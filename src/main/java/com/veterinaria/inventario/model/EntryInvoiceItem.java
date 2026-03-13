package com.veterinaria.inventario.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table("entry_invoice_item")
public class EntryInvoiceItem {
    @Id
    private Integer id;
    private Integer entryInvoiceId;
    private Integer productId;
    private Integer quantity;
    private Double unitPrice;
}
