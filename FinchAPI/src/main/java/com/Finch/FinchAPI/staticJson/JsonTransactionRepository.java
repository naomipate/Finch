package com.Finch.FinchAPI.repositories;

import com.Finch.FinchAPI.config.DummyDataStore;
import com.Finch.FinchAPI.domain.Transaction;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class JsonTransactionRepository implements TransactionRepository {
    private final DummyDataStore dataStore;

    public JsonTransactionRepository(DummyDataStore dataStore) {
        this.dataStore = dataStore;
    }

    @Override
    public Transaction save(Transaction transaction) {
        if (transaction.getId() == null) {
            transaction.setId(dataStore.nextTransactionId());
        }
        dataStore.transactions().put(transaction.getId(), copy(transaction));
        return copy(dataStore.transactions().get(transaction.getId()));
    }

    @Override
    public Optional<Transaction> findById(Long id) {
        return Optional.ofNullable(dataStore.transactions().get(id)).map(this::copy);
    }

    @Override
    public List<Transaction> findByUserId(Long userId) {
        return dataStore.transactions().values().stream()
                .filter(transaction -> transaction.getUserId().equals(userId))
                .map(this::copy)
                .toList();
    }

    @Override
    public List<Transaction> findByUserIdAndAccountId(Long userId, Long accountId) {
        return dataStore.transactions().values().stream()
                .filter(transaction -> transaction.getUserId().equals(userId) && transaction.getAccountId().equals(accountId))
                .map(this::copy)
                .toList();
    }

    @Override
    public List<Transaction> findByUserIdAndCategoryId(Long userId, Long categoryId) {
        return dataStore.transactions().values().stream()
                .filter(transaction -> transaction.getUserId().equals(userId) && transaction.getCategoryId().equals(categoryId))
                .map(this::copy)
                .toList();
    }

    @Override
    public void deleteById(Long id) {
        dataStore.transactions().remove(id);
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
