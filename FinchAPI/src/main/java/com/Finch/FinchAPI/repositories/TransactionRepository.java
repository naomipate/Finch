package com.Finch.FinchAPI.repositories;

import com.Finch.FinchAPI.domain.Transaction;
import java.util.List;
import java.util.Optional;

public interface TransactionRepository {
    Transaction save(Transaction transaction);
    Optional<Transaction> findById(Long id);
    List<Transaction> findByUserId(Long userId);
    List<Transaction> findByUserIdAndAccountId(Long userId, Long accountId);
    List<Transaction> findByUserIdAndCategoryId(Long userId, Long categoryId);
    void deleteById(Long id);
}
