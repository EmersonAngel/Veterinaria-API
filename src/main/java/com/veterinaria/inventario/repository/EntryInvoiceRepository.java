package com.veterinaria.inventario.repository;

import com.veterinaria.inventario.model.EntryInvoice;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EntryInvoiceRepository extends ReactiveCrudRepository<EntryInvoice, Integer> {
}
