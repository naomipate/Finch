package com.Finch.FinchAPI.repositories;

import com.Finch.FinchAPI.domain.Budget;
import java.time.YearMonth;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class InMemoryBudgetRepository implements BudgetRepository {
    private final ConcurrentHashMap<Long, Budget> storage = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1);

    @Override
    public Budget save(Budget budget) {
        if (budget.getId() == null) {
            budget.setId(sequence.getAndIncrement());
        }
        storage.put(budget.getId(), copy(budget));
        return copy(storage.get(budget.getId()));
    }

    @Override
    public Optional<Budget> findById(Long id) {
        return Optional.ofNullable(storage.get(id)).map(this::copy);
    }

    @Override
    public List<Budget> findByUserId(Long userId) {
        return storage.values().stream()
                .filter(budget -> budget.getUserId().equals(userId))
                .map(this::copy)
                .toList();
    }

    @Override
    public Optional<Budget> findByUserIdAndCategoryIdAndMonth(Long userId, Long categoryId, YearMonth month) {
        return storage.values().stream()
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
