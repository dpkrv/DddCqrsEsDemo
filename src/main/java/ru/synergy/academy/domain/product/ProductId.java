package ru.synergy.academy.domain.product;

import java.util.Objects;
import java.util.UUID;

public final class ProductId {
    private final UUID value;

    public ProductId(UUID value) {
        this.value = Objects.requireNonNull(value);
    }

    public UUID value() {
        return value;
    }

    public static ProductId random() {
        return new ProductId(UUID.randomUUID());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProductId)) return false;
        ProductId that = (ProductId) o;
        return value.equals(that.value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }

    @Override
    public String toString() {
        return "ProductId{" + value + '}';
    }
}