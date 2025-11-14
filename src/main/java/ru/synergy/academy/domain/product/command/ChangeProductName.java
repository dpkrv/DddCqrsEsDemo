package ru.synergy.academy.domain.product.command;

import ru.synergy.academy.domain.product.ProductId;

public final class ChangeProductName {
    private final ProductId id;
    private final String newName;

    public ChangeProductName(ProductId id, String newName) {
        this.id = id;
        this.newName = newName;
    }

    // ГЕТТЕРЫ — ЭТО ОБЯЗАТЕЛЬНО!
    public ProductId id() { return id; }
    public String newName() { return newName; }
}