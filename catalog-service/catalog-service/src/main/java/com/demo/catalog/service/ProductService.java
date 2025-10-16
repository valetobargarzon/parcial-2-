package com.demo.catalog.service;

import com.demo.catalog.model.Product;
import com.demo.catalog.repository.ProductRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public Flux<Product> findAll() { return repo.findAll(); }

    public Mono<Product> findById(Long id) { return repo.findById(id); }

    public Flux<Product> search(String q) {
        return (q == null || q.isBlank())
                ? repo.findAll()
                : repo.findByNameContainingIgnoreCase(q);
    }

    public Mono<Product> create(Product p) { return repo.save(p); }

    public Mono<Product> update(Long id, Product p) {
        return repo.findById(id)
                .flatMap(ex -> repo.save(new Product(
                        id,
                        p.name(),
                        p.description(),
                        p.price()
                )));
    }

    public Mono<Void> delete(Long id) { return repo.deleteById(id); }
}
