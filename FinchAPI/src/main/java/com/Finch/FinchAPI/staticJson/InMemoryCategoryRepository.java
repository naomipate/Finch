package com.Finch.FinchAPI.repositories;

import com.Finch.FinchAPI.domain.Category;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class InMemoryCategoryRepository implements CategoryRepository {
    private final ConcurrentHashMap<Long, Category> storage = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1);

    @Override
    public Category save(Category category) {
        if (category.getId() == null) {
            category.setId(sequence.getAndIncrement());
        }
        storage.put(category.getId(), copy(category));
        return copy(storage.get(category.getId()));
    }

    @Override
    public Optional<Category> findById(Long id) {
        return Optional.ofNullable(storage.get(id)).map(this::copy);
    }

    @Override
    public List<Category> findByUserId(Long userId) {
        return storage.values().stream()
                .filter(category -> category.getUserId().equals(userId))
                .map(this::copy)
                .toList();
    }

    private Category copy(Category category) {
        return new Category(category.getId(), category.getUserId(), category.getName(), category.getType());
    }
}
