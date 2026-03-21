package com.Finch.FinchAPI.repositories;

import com.Finch.FinchAPI.domain.Category;
import java.util.List;
import java.util.Optional;

public interface CategoryRepository {
    Category save(Category category);
    Optional<Category> findById(Long id);
    List<Category> findByUserId(Long userId);
}
