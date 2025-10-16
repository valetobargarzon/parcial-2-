package com.demo.order.service;

import com.demo.order.model.Item;
import com.demo.order.repository.ItemRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
public class ItemService {

    private final ItemRepository repo;

    // Constructor explícito: así inicializamos 'repo' sin Lombok
    public ItemService(ItemRepository repo) {
        this.repo = repo;
    }

    public Flux<Item> findAll() {
        return repo.findAll();
    }

    public Mono<Item> findById(Long id) {
        return repo.findById(id);
    }

    public Mono<Item> create(Item item) {
        Item toSave = new Item(
                null,
                item.name(),
                item.price(),
                item.createdAt() == null ? LocalDateTime.now() : item.createdAt()
        );
        return repo.save(toSave);
    }

    public Mono<Item> update(Long id, Item item) {
        return repo.findById(id)
                .flatMap(old -> {
                    Item updated = new Item(
                            old.id(),
                            item.name() != null ? item.name() : old.name(),
                            item.price() != null ? item.price() : old.price(),
                            old.createdAt()
                    );
                    return repo.save(updated);
                });
    }

    public Mono<Void> delete(Long id) {
        return repo.deleteById(id);
    }
}

