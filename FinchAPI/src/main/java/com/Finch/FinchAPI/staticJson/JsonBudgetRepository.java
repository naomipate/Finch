package com.Finch.FinchAPI.repositories;

import com.Finch.FinchAPI.config.DummyDataStore;
import com.Finch.FinchAPI.domain.Budget;
import java.time.YearMonth;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class JsonBudgetRepository implements BudgetRepository {
    private final DummyDataStore dataStore;

    public JsonBudgetRepository(DummyDataStore dataStore) {
        this.dataStore = dataStore;
    }

    @Override
    public Budget save(Budget budget) {
        if (budget.getId() == null) {
            budget.setId(dataStore.nextBudgetId());
        }
        dataStore.budgets().put(budget.getId(), copy(budget));
        return copy(dataStore.budgets().get(budget.getId()));
    }

    @Override
    public Optional<Budget> findById(Long id) {
        return Optional.ofNullable(dataStore.budgets().get(id)).map(this::copy);
    }

    @Override
    public List<Budget> findByUserId(Long userId) {
        return dataStore.budgets().values().stream()
                .filter(budget -> budget.getUserId().equals(userId))
                .map(this::copy)
                .toList();
    }

    @Override
    public Optional<Budget> findByUserIdAndCategoryIdAndMonth(Long userId, Long categoryId, YearMonth month) {
        return dataStore.budgets().values().stream()
                .filter(budget -> budget.getUserId().equals(userId)
                        && budget.getCategoryId().equals(categoryId)
                        && budget.getMonth().equals(month))
                .findFirst()
                .map(this::copy);
    }

    private Budget copy(Budget budget) {
        return new Budget(
                budget.getId(),
                budget.getUserId(),
                budget.getCategoryId(),
                budget.getName(),
                budget.getAmount(),
                budget.getMonth());
    }
}
