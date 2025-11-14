package ru.synergy.academy.domain.product.repository;

import ru.synergy.academy.domain.product.Product;
import ru.synergy.academy.domain.product.ProductId;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ProductEventStore {
    private final Map<ProductId, List<Object>> store = new ConcurrentHashMap<>();

    public void save(Product product) {
        store.computeIfAbsent(product.id(), k -> new ArrayList<>()).addAll(product.getChanges());
        product.clearChanges();
    }

    public Product load(ProductId id) {
        List<Object> events = store.getOrDefault(id, Collections.emptyList());
        return Product.replay(id, events);
    }
}