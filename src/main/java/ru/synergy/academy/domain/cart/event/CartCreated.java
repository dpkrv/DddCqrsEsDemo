package ru.synergy.academy.domain.cart.event;

import ru.synergy.academy.domain.cart.CartId;

public final class CartCreated {
    private final CartId cartId;

    public CartCreated(CartId cartId) {
        this.cartId = cartId;
    }

    public CartId cartId() { return cartId; }
}