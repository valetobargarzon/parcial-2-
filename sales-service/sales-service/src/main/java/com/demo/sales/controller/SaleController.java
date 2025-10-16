package com.demo.sales.controller;

import com.demo.sales.model.Sale;
import com.demo.sales.service.SaleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/sales")
public class SaleController {

    private final SaleService service;

    public SaleController(SaleService service) {
        this.service = service;
    }

    @GetMapping
    public Flux<Sale> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Mono<Sale> getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Sale> create(@Valid @RequestBody Sale sale) {
        return service.create(sale);
    }

    @PutMapping("/{id}")
    public Mono<Sale> update(@PathVariable Long id, @Valid @RequestBody Sale sale) {
        return service.update(id, sale);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> delete(@PathVariable Long id) {
        return service.delete(id);
    }
}
