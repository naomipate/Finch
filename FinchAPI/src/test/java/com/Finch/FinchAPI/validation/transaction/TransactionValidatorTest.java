package com.Finch.FinchAPI.validation.transaction;

import static org.junit.jupiter.api.Assertions.assertThrows;

import com.Finch.FinchAPI.domain.Account;
import com.Finch.FinchAPI.domain.Category;
import com.Finch.FinchAPI.domain.Transaction;
import com.Finch.FinchAPI.exceptions.ValidationException;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class TransactionValidatorTest {
    @Test
    void validateForUserRejectsCategoryTypeMismatch() {
        Transaction transaction = new Transaction(
                null,
                1L,
                10L,
                20L,
                "Salary correction",
                new BigDecimal("100.00"),
                LocalDate.parse("2026-03-20"),
                Transaction.TransactionType.INCOME);
        Account account = new Account(10L, 1L, "Checking", new BigDecimal("100.00"));
        Category category = new Category(20L, 1L, "Groceries", Category.CategoryType.EXPENSE);

        TransactionValidator validator = new TransactionValidator();

        assertThrows(ValidationException.class, () -> validator.validateForUser(1L, transaction, account, category));
    }
}
