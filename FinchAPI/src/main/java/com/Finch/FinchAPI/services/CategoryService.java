package com.Finch.FinchAPI.services;

import com.Finch.FinchAPI.domain.Category;
import com.Finch.FinchAPI.dto.category.CategoryResponse;
import com.Finch.FinchAPI.dto.category.CreateCategoryRequest;
import com.Finch.FinchAPI.exceptions.ValidationException;
import com.Finch.FinchAPI.mapper.CategoryMapper;
import com.Finch.FinchAPI.repositories.CategoryRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public CategoryService(CategoryRepository categoryRepository, CategoryMapper categoryMapper) {
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
    }

    public CategoryResponse createCategory(Long userId, CreateCategoryRequest request) {
        if (request.getName() == null || request.getName().isBlank()) {
            throw new ValidationException("Category name is required");
        }
        if (request.getType() == null || request.getType().isBlank()) {
            throw new ValidationException("Category type is required");
        }

        Category category = new Category(
                null,
                userId,
                request.getName(),
                Category.CategoryType.valueOf(request.getType().toUpperCase()));
        return categoryMapper.toResponse(categoryRepository.save(category));
    }

    public List<CategoryResponse> listCategories(Long userId) {
        return categoryRepository.findByUserId(userId).stream()
                .map(categoryMapper::toResponse)
                .toList();
    }
}
