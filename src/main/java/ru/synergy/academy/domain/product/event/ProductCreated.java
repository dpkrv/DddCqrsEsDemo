package ru.synergy.academy.domain.product.event;

import ru.synergy.academy.domain.product.ProductId;

public final class ProductCreated {
    private final ProductId productId;
    private final String name;

    public ProductCreated(ProductId productId, String name) {
        this.productId = productId;
        this.name = name;
    }

    public ProductId productId() { return productId; }
    public String name() { return name; }
}