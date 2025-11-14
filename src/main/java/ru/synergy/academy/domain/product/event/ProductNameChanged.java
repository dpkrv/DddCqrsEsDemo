package ru.synergy.academy.domain.product.event;

import ru.synergy.academy.domain.product.ProductId;

public final class ProductNameChanged {
    private final ProductId productId;
    private final String newName;

    public ProductNameChanged(ProductId productId, String newName) {
        this.productId = productId;
        this.newName = newName;
    }

    public ProductId productId() { return productId; }
    public String newName() { return newName; }
}