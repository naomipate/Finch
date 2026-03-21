package com.Finch.FinchAPI.repositories;

import com.Finch.FinchAPI.config.DummyDataStore;
import com.Finch.FinchAPI.domain.Category;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class JsonCategoryRepository implements CategoryRepository {
    private final DummyDataStore dataStore;

    public JsonCategoryRepository(DummyDataStore dataStore) {
        this.dataStore = dataStore;
    }

    @Override
    public Category save(Category category) {
        if (category.getId() == null) {
            category.setId(dataStore.nextCategoryId());
        }
        dataStore.categories().put(category.getId(), copy(category));
        return copy(dataStore.categories().get(category.getId()));
    }

    @Override
    public Optional<Category> findById(Long id) {
        return Optional.ofNullable(dataStore.categories().get(id)).map(this::copy);
    }

    @Override
    public List<Category> findByUserId(Long userId) {
        return dataStore.categories().values().stream()
                .filter(category -> category.getUserId().equals(userId))
                .map(this::copy)
                .toList();
    }

    private Category copy(Category category) {
        return new Category(category.getId(), category.getUserId(), category.getName(), category.getType());
    }
}
