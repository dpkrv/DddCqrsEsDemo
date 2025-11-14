package ru.synergy.academy.domain.product.query;

import ru.synergy.academy.domain.product.ProductId;

public final class ProductView {
    private final ProductId id;
    private final String name;

    public ProductView(ProductId id, String name) {
        this.id = id;
        this.name = name;
    }

    public ProductId id() { return id; }
    public String name() { return name; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProductView)) return false;
        ProductView that = (ProductView) o;
        return id.equals(that.id) && name.equals(that.name);
    }

    @Override
    public int hashCode() {
        return 31 * id.hashCode() + name.hashCode();
    }

    @Override
    public String toString() {
        return "ProductView{id=" + id + ", name='" + name + "'}";
    }
}