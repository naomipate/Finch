package com.Finch.FinchAPI.controllers;

import com.Finch.FinchAPI.dto.budget.BudgetResponse;
import com.Finch.FinchAPI.dto.budget.CreateBudgetRequest;
import com.Finch.FinchAPI.services.BudgetService;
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
@RequestMapping("/api/budgets")
public class BudgetController {
    private final BudgetService budgetService;

    public BudgetController(BudgetService budgetService) {
        this.budgetService = budgetService;
    }

    @PostMapping
    public ResponseEntity<BudgetResponse> createBudget(
            @RequestAttribute("authenticatedUserId") Long userId,
            @RequestBody CreateBudgetRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(budgetService.createBudget(userId, request));
    }

    @GetMapping
    public ResponseEntity<List<BudgetResponse>> listBudgets(@RequestAttribute("authenticatedUserId") Long userId) {
        return ResponseEntity.ok(budgetService.listBudgets(userId));
    }
}
