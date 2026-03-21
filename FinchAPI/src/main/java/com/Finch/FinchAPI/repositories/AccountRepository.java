package com.Finch.FinchAPI.repositories;

import com.Finch.FinchAPI.domain.Account;
import java.util.List;
import java.util.Optional;

public interface AccountRepository {
    Account save(Account account);
    Optional<Account> findById(Long id);
    List<Account> findByUserId(Long userId);
}
