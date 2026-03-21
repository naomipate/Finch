package com.Finch.FinchAPI.repositories;

import com.Finch.FinchAPI.domain.Budget;
import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

public interface BudgetRepository {
    Budget save(Budget budget);
    Optional<Budget> findById(Long id);
    List<Budget> findByUserId(Long userId);
    Optional<Budget> findByUserIdAndCategoryIdAndMonth(Long userId, Long categoryId, YearMonth month);
}
