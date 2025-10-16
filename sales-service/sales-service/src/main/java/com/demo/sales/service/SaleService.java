package com.demo.sales.service;

import com.demo.sales.model.Sale;
import com.demo.sales.repository.SaleRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
public class SaleService {

    private final SaleRepository repo;

    public SaleService(SaleRepository repo) {
        this.repo = repo;
    }

    public Flux<Sale> findAll() {
        return repo.findAll();
    }

    public Mono<Sale> findById(Long id) {
        return repo.findById(id);
    }

    public Mono<Sale> create(Sale sale) {
        Sale toSave = new Sale(
                null,
                sale.orderId(),
                sale.total(),
                sale.paymentMethod(),
                sale.createdAt() != null ? sale.createdAt() : LocalDateTime.now()
        );
        return repo.save(toSave);
    }

    public Mono<Sale> update(Long id, Sale sale) {
        return repo.findById(id)
                .flatMap(existing -> repo.save(new Sale(
                        id,
                        sale.orderId(),
                        sale.total(),
                        sale.paymentMethod(),
                        sale.createdAt() != null ? sale.createdAt() : existing.createdAt()
                )));
    }

    public Mono<Void> delete(Long id) {
        return repo.deleteById(id);
    }
}

