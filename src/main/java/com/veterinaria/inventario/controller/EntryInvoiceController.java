package com.veterinaria.inventario.controller;

import com.veterinaria.inventario.model.EntryInvoice;
import com.veterinaria.inventario.service.EntryInvoiceService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/entry-invoices")
public class EntryInvoiceController {
    private final EntryInvoiceService service;

    public EntryInvoiceController(EntryInvoiceService service) {
        this.service = service;
    }

    @PostMapping
    public Mono<EntryInvoice> create(@RequestBody EntryInvoice invoice) {
        return service.createInvoice(invoice);
    }
}
