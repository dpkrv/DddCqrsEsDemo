package ru.synergy.academy.domain.product.handler;

import ru.synergy.academy.domain.product.ProductId;
import ru.synergy.academy.domain.product.repository.ProductEventStore;
import ru.synergy.academy.domain.product.query.ProductView;

public class ProductQueryHandler {
    private final ProductEventStore store;

    public ProductQueryHandler(ProductEventStore store) {
        this.store = store;
    }

    public ProductView getProduct(ProductId id) {
        var product = store.load(id);
        return new ProductView(product.id(), product.name());
    }
}