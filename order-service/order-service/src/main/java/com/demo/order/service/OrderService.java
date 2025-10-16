package com.demo.order.service;

import com.demo.order.model.Order;
import com.demo.order.repository.OrderRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
public class OrderService {

    private final OrderRepository repo;

    public OrderService(OrderRepository repo) {
        this.repo = repo;
    }

    public Flux<Order> findAll() {
        return repo.findAll();
    }

    public Mono<Order> findById(Long id) {
        return repo.findById(id);
    }

    public Mono<Order> create(Order order) {
        Order toSave = new Order(
                null,
                order.customerName(),
                order.address(),
                order.status(),
                order.createdAt() != null ? order.createdAt() : LocalDateTime.now()
        );
        return repo.save(toSave);
    }

    public Mono<Order> update(Long id, Order order) {
        return repo.findById(id)
                .flatMap(existing ->
                        repo.save(new Order(
                                id,
                                order.customerName(),
                                order.address(),
                                order.status(),
                                order.createdAt() != null ? order.createdAt() : existing.createdAt()
                        )));
    }

    public Mono<Void> delete(Long id) {
        return repo.deleteById(id);
    }
}



