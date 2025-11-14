package ru.synergy.academy.domain.product;

import ru.synergy.academy.domain.product.event.*;

import java.util.*;

public class Product {
    private final ProductId id;
    private String name;
    private final List<Object> changes = new ArrayList<>();

    private Product(ProductId id, List<Object> events) {
        this.id = id;
        for (Object event : events) {
            apply(event);
        }
    }

    public static Product create(ProductId id, String name) {
        Product p = new Product(id, Collections.emptyList());
        p.record(new ProductCreated(id, name));
        return p;
    }

    public void changeName(String newName) {
        if (newName == null || newName.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        record(new ProductNameChanged(id, newName));
    }

    private void apply(Object event) {
        if (event instanceof ProductCreated) {
            ProductCreated e = (ProductCreated) event;
            this.name = e.name();
        } else if (event instanceof ProductNameChanged) {
            ProductNameChanged e = (ProductNameChanged) event;
            this.name = e.newName();
        }
    }

    private void record(Object event) {
        changes.add(event);
        apply(event);
    }

    public List<Object> getChanges() {
        return List.copyOf(changes);
    }

    public void clearChanges() {
        changes.clear();
    }

    public ProductId id() { return id; }
    public String name() { return name; }

    public static Product replay(ProductId id, List<Object> events) {
        return new Product(id, events);
    }
}