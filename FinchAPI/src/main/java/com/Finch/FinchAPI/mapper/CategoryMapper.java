package com.Finch.FinchAPI.mapper;

import com.Finch.FinchAPI.domain.Category;
import com.Finch.FinchAPI.dto.category.CategoryResponse;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {
    public CategoryResponse toResponse(Category category) {
        return new CategoryResponse(category.getId(), category.getName(), category.getType().name());
    }
}
