package com.Finch.FinchAPI.controllers;

import com.Finch.FinchAPI.dto.category.CategoryResponse;
import com.Finch.FinchAPI.dto.category.CreateCategoryRequest;
import com.Finch.FinchAPI.services.CategoryService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping
    public ResponseEntity<CategoryResponse> createCategory(
            @RequestAttribute("authenticatedUserId") Long userId,
            @RequestBody CreateCategoryRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(categoryService.createCategory(userId, request));
    }

    @GetMapping
    public ResponseEntity<List<CategoryResponse>> listCategories(@RequestAttribute("authenticatedUserId") Long userId) {
        return ResponseEntity.ok(categoryService.listCategories(userId));
    }
}
