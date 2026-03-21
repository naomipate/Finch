package com.Finch.FinchAPI.services;

import com.Finch.FinchAPI.domain.Budget;
import com.Finch.FinchAPI.domain.Category;
import com.Finch.FinchAPI.domain.Transaction;
import com.Finch.FinchAPI.dto.budget.BudgetResponse;
import com.Finch.FinchAPI.dto.budget.CreateBudgetRequest;
import com.Finch.FinchAPI.exceptions.NotFoundException;
import com.Finch.FinchAPI.mapper.BudgetMapper;
import com.Finch.FinchAPI.repositories.BudgetRepository;
import com.Finch.FinchAPI.repositories.CategoryRepository;
import com.Finch.FinchAPI.repositories.TransactionRepository;
import com.Finch.FinchAPI.validation.budget.BudgetValidator;
import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class BudgetService {
    private final BudgetRepository budgetRepository;
    private final CategoryRepository categoryRepository;
    private final TransactionRepository transactionRepository;
    private final BudgetValidator budgetValidator;
    private final BudgetMapper budgetMapper;

    public BudgetService(
            BudgetRepository budgetRepository,
            CategoryRepository categoryRepository,
            TransactionRepository transactionRepository,
            BudgetValidator budgetValidator,
            BudgetMapper budgetMapper) {
        this.budgetRepository = budgetRepository;
        this.categoryRepository = categoryRepository;
        this.transactionRepository = transactionRepository;
        this.budgetValidator = budgetValidator;
        this.budgetMapper = budgetMapper;
    }

    public BudgetResponse createBudget(Long userId, CreateBudgetRequest request) {
        Budget budget = new Budget(
                null,
                userId,
                request.getCategoryId(),
                request.getName(),
                BigDecimal.valueOf(request.getAmount()),
                YearMonth.parse(request.getMonth()));

        Category category = getCategory(request.getCategoryId());
        budgetValidator.validateForCreate(
                userId,
                budget,
                category,
                budgetRepository.findByUserIdAndCategoryIdAndMonth(userId, request.getCategoryId(), budget.getMonth()));

        Budget savedBudget = budgetRepository.save(budget);
        return budgetMapper.toResponse(savedBudget, calculateSpent(userId, savedBudget));
    }

    public List<BudgetResponse> listBudgets(Long userId) {
        return budgetRepository.findByUserId(userId).stream()
                .map(budget -> budgetMapper.toResponse(budget, calculateSpent(userId, budget)))
                .toList();
    }

    private Category getCategory(Long categoryId) {
        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new NotFoundException("Category not found"));
    }

    private BigDecimal calculateSpent(Long userId, Budget budget) {
        return transactionRepository.findByUserIdAndCategoryId(userId, budget.getCategoryId()).stream()
                .filter(transaction -> transaction.getType() == Transaction.TransactionType.EXPENSE)
                .filter(transaction -> YearMonth.from(transaction.getDate()).equals(budget.getMonth()))
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
