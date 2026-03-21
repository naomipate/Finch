package com.Finch.FinchAPI.config;

import com.Finch.FinchAPI.domain.Account;
import com.Finch.FinchAPI.domain.Budget;
import com.Finch.FinchAPI.domain.Category;
import com.Finch.FinchAPI.domain.Transaction;
import com.Finch.FinchAPI.domain.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;

@Component
public class DummyDataStore {
    private final ConcurrentHashMap<Long, User> users;
    private final ConcurrentHashMap<Long, Account> accounts;
    private final ConcurrentHashMap<Long, Category> categories;
    private final ConcurrentHashMap<Long, Budget> budgets;
    private final ConcurrentHashMap<Long, Transaction> transactions;
    private final AtomicLong userSequence;
    private final AtomicLong accountSequence;
    private final AtomicLong categorySequence;
    private final AtomicLong budgetSequence;
    private final AtomicLong transactionSequence;

    public DummyDataStore(
            ObjectMapper objectMapper,
            ResourceLoader resourceLoader,
            @Value("${finch.dummy-data.location:classpath:dummy-data.json}") String location) {
        DummyDataDocument document = loadDocument(objectMapper, resourceLoader, location);
        this.users = toMap(document.users(), User::getId);
        this.accounts = toMap(document.accounts(), Account::getId);
        this.categories = toMap(document.categories(), Category::getId);
        this.budgets = toMap(document.budgets(), Budget::getId);
        this.transactions = toMap(document.transactions(), Transaction::getId);
        this.userSequence = nextSequence(this.users);
        this.accountSequence = nextSequence(this.accounts);
        this.categorySequence = nextSequence(this.categories);
        this.budgetSequence = nextSequence(this.budgets);
        this.transactionSequence = nextSequence(this.transactions);
    }

    public Map<Long, User> users() {
        return users;
    }

    public Map<Long, Account> accounts() {
        return accounts;
    }

    public Map<Long, Category> categories() {
        return categories;
    }

    public Map<Long, Budget> budgets() {
        return budgets;
    }

    public Map<Long, Transaction> transactions() {
        return transactions;
    }

    public long nextUserId() {
        return userSequence.getAndIncrement();
    }

    public long nextAccountId() {
        return accountSequence.getAndIncrement();
    }

    public long nextCategoryId() {
        return categorySequence.getAndIncrement();
    }

    public long nextBudgetId() {
        return budgetSequence.getAndIncrement();
    }

    public long nextTransactionId() {
        return transactionSequence.getAndIncrement();
    }

    private DummyDataDocument loadDocument(ObjectMapper objectMapper, ResourceLoader resourceLoader, String location) {
        try {
            Resource resource = resourceLoader.getResource(location);
            try (InputStream inputStream = resource.getInputStream()) {
                DummyDataDocument document = objectMapper.readValue(inputStream, DummyDataDocument.class);
                return document == null ? DummyDataDocument.empty() : document.normalized();
            }
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to load dummy data from " + location, exception);
        }
    }

    private <T> ConcurrentHashMap<Long, T> toMap(List<T> items, IdExtractor<T> idExtractor) {
        ConcurrentHashMap<Long, T> map = new ConcurrentHashMap<>();
        for (T item : items) {
            map.put(idExtractor.getId(item), item);
        }
        return map;
    }

    private <T> AtomicLong nextSequence(Map<Long, T> map) {
        long nextValue = map.keySet().stream().mapToLong(Long::longValue).max().orElse(0L) + 1L;
        return new AtomicLong(nextValue);
    }

    @FunctionalInterface
    private interface IdExtractor<T> {
        Long getId(T item);
    }

    private record DummyDataDocument(
            List<User> users,
            List<Account> accounts,
            List<Category> categories,
            List<Budget> budgets,
            List<Transaction> transactions) {
        private static DummyDataDocument empty() {
            return new DummyDataDocument(List.of(), List.of(), List.of(), List.of(), List.of());
        }

        private DummyDataDocument normalized() {
            return new DummyDataDocument(
                    users == null ? List.of() : users,
                    accounts == null ? List.of() : accounts,
                    categories == null ? List.of() : categories,
                    budgets == null ? List.of() : budgets,
                    transactions == null ? List.of() : transactions);
        }
    }
}
