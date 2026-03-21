package com.Finch.FinchAPI.repositories;

import com.Finch.FinchAPI.config.DummyDataStore;
import com.Finch.FinchAPI.domain.Account;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class JsonAccountRepository implements AccountRepository {
    private final DummyDataStore dataStore;

    public JsonAccountRepository(DummyDataStore dataStore) {
        this.dataStore = dataStore;
    }

    @Override
    public Account save(Account account) {
        if (account.getId() == null) {
            account.setId(dataStore.nextAccountId());
        }
        dataStore.accounts().put(account.getId(), copy(account));
        return copy(dataStore.accounts().get(account.getId()));
    }

    @Override
    public Optional<Account> findById(Long id) {
        return Optional.ofNullable(dataStore.accounts().get(id)).map(this::copy);
    }

    @Override
    public List<Account> findByUserId(Long userId) {
        return dataStore.accounts().values().stream()
                .filter(account -> account.getUserId().equals(userId))
                .map(this::copy)
                .toList();
    }

    private Account copy(Account account) {
        return new Account(account.getId(), account.getUserId(), account.getName(), account.getBalance());
    }
}
