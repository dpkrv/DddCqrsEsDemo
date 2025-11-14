package ru.synergy.academy.domain.cart.event;

import ru.synergy.academy.domain.cart.CartId;
import ru.synergy.academy.domain.product.ProductId;

public final class ProductRemovedFromCart {
    private final CartId cartId;
    private final ProductId productId;

    public ProductRemovedFromCart(CartId cartId, ProductId productId) {
        this.cartId = cartId;
        this.productId = productId;
    }

    public CartId cartId() { return cartId; }
    public ProductId productId() { return productId; }
}