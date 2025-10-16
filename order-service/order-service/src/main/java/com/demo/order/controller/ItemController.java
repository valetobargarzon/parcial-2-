package com.demo.order.controller;

import com.demo.order.model.Item;
import com.demo.order.service.ItemService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Validated
@RestController
// Si quieres un prefijo como /api, usa: @RequestMapping("/api")
@RequestMapping
public class ItemController {

    private final ItemService service;

    public ItemController(ItemService service) {
        this.service = service;
    }

    // Listar todos los items
    @GetMapping("/items")
    public Flux<Item> getAll() {
        return service.findAll();
    }

    // Obtener un item por id
    @GetMapping("/items/{id}")
    public Mono<Item> getById(@PathVariable Long id) {
        return service.findById(id);
    }

    // Crear un item
    @PostMapping("/items")
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Item> create(@Valid @RequestBody Item item) {
        return service.create(item);
    }

    // Actualizar un item (reemplazo completo)
    @PutMapping("/items/{id}")
    public Mono<Item> update(@PathVariable Long id, @Valid @RequestBody Item item) {
        return service.update(id, item);
    }

    // Eliminar un item
    @DeleteMapping("/items/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> delete(@PathVariable Long id) {
        return service.delete(id);
    }
}


