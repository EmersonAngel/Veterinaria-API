package com.veterinaria.inventario.service;

import com.veterinaria.inventario.model.EntryInvoice;
import com.veterinaria.inventario.model.Movement;
import com.veterinaria.inventario.repository.EntryInvoiceRepository;
import com.veterinaria.inventario.repository.EntryInvoiceItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class EntryInvoiceService {
    private final EntryInvoiceRepository invoiceRepo;
    private final MovementService movementService;

    public EntryInvoiceService(EntryInvoiceRepository invoiceRepo, MovementService movementService) {
        this.invoiceRepo = invoiceRepo;
        this.movementService = movementService;
    }

    @Transactional
    public Mono<EntryInvoice> createInvoice(EntryInvoice invoice) {
        return invoiceRepo.save(invoice)
                .flatMap(savedInvoice ->
                        Flux.fromIterable(invoice.getItems())
                                .flatMap(item -> {
                                    Movement m = new Movement();
                                    m.setProductId(item.getProductId());
                                    m.setQuantity(item.getQuantity());
                                    m.setType("ENTRY");
                                    m.setReference(savedInvoice.getNumber());
                                    m.setNote("Ingreso por Factura: " + savedInvoice.getNumber());
                                    return movementService.executeMovement(m);
                                })
                                .then(Mono.just(savedInvoice))
                );
    }
}
