package com.veterinaria.inventario.repository;

import com.veterinaria.inventario.model.EntryInvoiceItem;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EntryInvoiceItemRepository extends ReactiveCrudRepository<EntryInvoiceItem, Integer> {
}
