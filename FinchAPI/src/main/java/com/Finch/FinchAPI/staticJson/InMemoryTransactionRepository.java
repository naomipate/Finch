package com.Finch.FinchAPI.repositories;

import com.Finch.FinchAPI.domain.Transaction;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class InMemoryTransactionRepository implements TransactionRepository {
    private final ConcurrentHashMap<Long, Transaction> storage = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1);

    @Override
    public Transaction save(Transaction transaction) {
        if (transaction.getId() == null) {
            transaction.setId(sequence.getAndIncrement());
        }
        storage.put(transaction.getId(), copy(transaction));
        return copy(storage.get(transaction.getId()));
    }

    @Override
    public Optional<Transaction> findById(Long id) {
        return Optional.ofNullable(storage.get(id)).map(this::copy);
    }

    @Override
    public List<Transaction> findByUserId(Long userId) {
        return storage.values().stream()
                .filter(transaction -> transaction.getUserId().equals(userId))
                .map(this::copy)
                .toList();
    }

    @Override
    public List<Transaction> findByUserIdAndAccountId(Long userId, Long accountId) {
        return storage.values().stream()
                .filter(transaction -> transaction.getUserId().equals(userId) && transaction.getAccountId().equals(accountId))
                .map(this::copy)
                .toList();
    }

    @Override
    public List<Transaction> findByUserIdAndCategoryId(Long userId, Long categoryId) {
        return storage.values().stream()
                .filter(transaction -> transaction.getUserId().equals(userId) && transaction.getCategoryId().equals(categoryId))
                .map(this::copy)
                .toList();
    }

    @Override
    public void deleteById(Long id) {
        storage.remove(id);
    }

    private Transaction copy(Transaction transaction) {
        return new Transaction(
                transaction.getId(),
                transaction.getUserId(),
                transaction.getAccountId(),
                transaction.getCategoryId(),
                transaction.getDescription(),
                transaction.getAmount(),
                transaction.getDate(),
                transaction.getType());
    }
}
