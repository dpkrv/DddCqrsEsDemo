package ru.synergy.academy.domain.product;

import java.util.*;

public class EventStore {
    private final Map<ProductId, List<Object>> events = new HashMap<>();

    // Сохраняем события
    public void save(ProductId id, List<Object> changes) {
        events.computeIfAbsent(id, k -> new ArrayList<>()).addAll(changes);
    }

    // Загружаем историю событий
    public List<Object> loadEvents(ProductId id) {
        return events.getOrDefault(id, Collections.emptyList());
    }

    // Загружаем и восстанавливаем агрегат
    public Product load(ProductId id) {
        List<Object> history = loadEvents(id);
        return Product.replay(id, history);
    }
}