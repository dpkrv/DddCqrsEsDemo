package ru.synergy.academy.domain.cart;

import ru.synergy.academy.domain.cart.event.*;
import ru.synergy.academy.domain.product.ProductId;

import java.util.*;

public class Cart {
    private final CartId id;
    private final Set<ProductId> items = new HashSet<>();
    private final List<Object> changes = new ArrayList<>();

    private Cart(CartId id, List<Object> events) {
        this.id = id;
        for (Object event : events) {
            apply(event);
        }
    }

    public static Cart create(CartId id) {
        Cart c = new Cart(id, Collections.emptyList());
        c.record(new CartCreated(id));
        return c;
    }

    public void addProduct(ProductId productId) {
        if (productId == null) throw new IllegalArgumentException("Product ID cannot be null");
        record(new ProductAddedToCart(id, productId));
    }

    public void removeProduct(ProductId productId) {
        if (productId == null) throw new IllegalArgumentException("Product ID cannot be null");
        record(new ProductRemovedFromCart(id, productId));
    }

    private void apply(Object e) {
        if (e instanceof CartCreated) {
            // ничего не делаем
        } else if (e instanceof ProductAddedToCart) {
            ProductAddedToCart ev = (ProductAddedToCart) e;
            items.add(ev.productId());
        } else if (e instanceof ProductRemovedFromCart) {
            ProductRemovedFromCart ev = (ProductRemovedFromCart) e;
            items.remove(ev.productId());
        }
    }

    private void record(Object e) {
        changes.add(e);
        apply(e);
    }

    public List<Object> getChanges() {
        return List.copyOf(changes);
    }

    public void clearChanges() {
        changes.clear();
    }

    public CartId id() {
        return id;
    }

    public Set<ProductId> items() {
        return Set.copyOf(items);
    }

    public static Cart replay(CartId id, List<Object> events) {
        return new Cart(id, events);
    }
}