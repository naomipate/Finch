package com.Finch.FinchAPI.services;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.Finch.FinchAPI.domain.Account;
import com.Finch.FinchAPI.domain.Category;
import com.Finch.FinchAPI.dto.transaction.CreateTransactionRequest;
import com.Finch.FinchAPI.dto.transaction.TransactionResponse;
import com.Finch.FinchAPI.mapper.TransactionMapper;
import com.Finch.FinchAPI.repositories.AccountRepository;
import com.Finch.FinchAPI.repositories.CategoryRepository;
import com.Finch.FinchAPI.repositories.InMemoryAccountRepository;
import com.Finch.FinchAPI.repositories.InMemoryCategoryRepository;
import com.Finch.FinchAPI.repositories.InMemoryTransactionRepository;
import com.Finch.FinchAPI.repositories.TransactionRepository;
import com.Finch.FinchAPI.validation.transaction.TransactionValidator;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class TransactionServiceTest {
    @Test
    void createTransactionUpdatesBalanceAndReturnsResponse() {
        TransactionRepository transactionRepository = new InMemoryTransactionRepository();
        AccountRepository accountRepository = new InMemoryAccountRepository();
        CategoryRepository categoryRepository = new InMemoryCategoryRepository();
        TransactionService service = new TransactionService(
                transactionRepository,
                accountRepository,
                categoryRepository,
                new TransactionValidator(),
                new TransactionMapper());

        Account account = accountRepository.save(new Account(null, 1L, "Checking", new BigDecimal("100.00")));
        Category category = categoryRepository.save(new Category(null, 1L, "Groceries", Category.CategoryType.EXPENSE));

        CreateTransactionRequest request = new CreateTransactionRequest();
        request.setAccountId(account.getId());
        request.setCategoryId(category.getId());
        request.setDescription("Food");
        request.setAmount(25.50);
        request.setDate("2026-03-20");
        request.setType("EXPENSE");

        TransactionResponse response = service.createTransaction(1L, request);

        assertEquals("Food", response.getDescription());
        assertEquals(74.50, accountRepository.findById(account.getId()).orElseThrow().getBalance().doubleValue(), 0.001);
        assertEquals("EXPENSE", response.getType());
    }
}
