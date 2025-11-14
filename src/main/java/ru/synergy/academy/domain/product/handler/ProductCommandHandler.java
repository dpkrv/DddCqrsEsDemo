package ru.synergy.academy.domain.product.handler;

import ru.synergy.academy.domain.product.Product;
import ru.synergy.academy.domain.product.EventStore;
import ru.synergy.academy.domain.product.command.CreateProduct;
import ru.synergy.academy.domain.product.command.ChangeProductName;

public class ProductCommandHandler {

    private final EventStore store;

    public ProductCommandHandler(EventStore store) {
        this.store = store;
    }

    public void handle(CreateProduct cmd) {
        Product product = Product.create(cmd.id(), cmd.name());
        store.save(product.id(), product.getChanges());
        product.clearChanges();
    }

    public void handle(ChangeProductName cmd) {
        Product product = store.load(cmd.id());
        if (product == null) {
            throw new IllegalArgumentException("Product not found: " + cmd.id());
        }
        product.changeName(cmd.newName());
        store.save(product.id(), product.getChanges());
        product.clearChanges();
    }
}