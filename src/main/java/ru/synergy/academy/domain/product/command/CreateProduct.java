package ru.synergy.academy.domain.product.command;

import ru.synergy.academy.domain.product.ProductId;

public final class CreateProduct {
    private final ProductId id;
    private final String name;

    public CreateProduct(ProductId id, String name) {
        this.id = id;
        this.name = name;
    }

    // ГЕТТЕРЫ — ЭТО ОБЯЗАТЕЛЬНО!
    public ProductId id() { return id; }
    public String name() { return name; }
}