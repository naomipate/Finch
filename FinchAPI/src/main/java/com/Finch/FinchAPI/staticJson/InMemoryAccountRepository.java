package com.Finch.FinchAPI.repositories;

import com.Finch.FinchAPI.domain.Account;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class InMemoryAccountRepository implements AccountRepository {
    private final ConcurrentHashMap<Long, Account> storage = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1);

    @Override
    public Account save(Account account) {
        if (account.getId() == null) {
            account.setId(sequence.getAndIncrement());
        }
        storage.put(account.getId(), copy(account));
        return copy(storage.get(account.getId()));
    }

    @Override
    public Optional<Account> findById(Long id) {
        return Optional.ofNullable(storage.get(id)).map(this::copy);
    }

    @Override
    public List<Account> findByUserId(Long userId) {
        return storage.values().stream()
                .filter(account -> account.getUserId().equals(userId))
                .map(this::copy)
                .toList();
    }

    private Account copy(Account account) {
        return new Account(account.getId(), account.getUserId(), account.getName(), account.getBalance());
    }
}
