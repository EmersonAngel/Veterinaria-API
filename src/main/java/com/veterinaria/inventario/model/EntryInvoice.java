package com.veterinaria.inventario.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.relational.core.mapping.Table;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table("entry_invoice")
public class EntryInvoice {
    @Id
    private Integer id;
    private String number;
    private String supplierName;
    private LocalDateTime invoiceDate;
    private String note;

    @Transient
    private List<EntryInvoiceItem> items;
}
