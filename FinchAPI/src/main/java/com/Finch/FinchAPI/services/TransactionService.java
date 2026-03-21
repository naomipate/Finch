package com.Finch.FinchAPI.services;

import com.Finch.FinchAPI.domain.Account;
import com.Finch.FinchAPI.domain.Category;
import com.Finch.FinchAPI.domain.Transaction;
import com.Finch.FinchAPI.dto.transaction.CreateTransactionRequest;
import com.Finch.FinchAPI.dto.transaction.TransactionResponse;
import com.Finch.FinchAPI.dto.transaction.UpdateTransactionRequest;
import com.Finch.FinchAPI.exceptions.NotFoundException;
import com.Finch.FinchAPI.mapper.TransactionMapper;
import com.Finch.FinchAPI.repositories.AccountRepository;
import com.Finch.FinchAPI.repositories.CategoryRepository;
import com.Finch.FinchAPI.repositories.TransactionRepository;
import com.Finch.FinchAPI.validation.transaction.TransactionValidator;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
    private final CategoryRepository categoryRepository;
    private final TransactionValidator transactionValidator;
    private final TransactionMapper transactionMapper;

    public TransactionService(
            TransactionRepository transactionRepository,
            AccountRepository accountRepository,
            CategoryRepository categoryRepository,
            TransactionValidator transactionValidator,
            TransactionMapper transactionMapper) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
        this.categoryRepository = categoryRepository;
        this.transactionValidator = transactionValidator;
        this.transactionMapper = transactionMapper;
    }

    public TransactionResponse createTransaction(Long userId, CreateTransactionRequest request) {
        Transaction transaction = transactionMapper.toDomain(
                userId,
                request.getAccountId(),
                request.getCategoryId(),
                request.getDescription(),
                request.getAmount(),
                request.getDate(),
                request.getType());

        Account account = getAccount(request.getAccountId());
        Category category = getCategory(request.getCategoryId());
        transactionValidator.validateForUser(userId, transaction, account, category);
        applyAccountBalance(account, transaction.getType(), transaction.getAmount());
        accountRepository.save(account);

        Transaction savedTransaction = transactionRepository.save(transaction);
        return transactionMapper.toResponse(savedTransaction);
    }

    public TransactionResponse updateTransaction(Long userId, Long transactionId, UpdateTransactionRequest request) {
        Transaction existing = getOwnedTransaction(userId, transactionId);
        Account previousAccount = getAccount(existing.getAccountId());
        revertAccountBalance(previousAccount, existing.getType(), existing.getAmount());
        accountRepository.save(previousAccount);

        Long accountId = request.getAccountId() != null ? request.getAccountId() : existing.getAccountId();
        Long categoryId = request.getCategoryId() != null ? request.getCategoryId() : existing.getCategoryId();
        String description = request.getDescription() != null ? request.getDescription() : existing.getDescription();
        double amount = request.getAmount() != null ? request.getAmount() : existing.getAmount().doubleValue();
        String date = request.getDate() != null ? request.getDate() : existing.getDate().toString();
        String type = request.getType() != null ? request.getType() : existing.getType().name();

        Transaction updated = transactionMapper.toDomain(userId, accountId, categoryId, description, amount, date, type);
        updated.setId(existing.getId());

        Account account = getAccount(accountId);
        Category category = getCategory(categoryId);
        transactionValidator.validateForUser(userId, updated, account, category);
        applyAccountBalance(account, updated.getType(), updated.getAmount());
        accountRepository.save(account);

        return transactionMapper.toResponse(transactionRepository.save(updated));
    }

    public void deleteTransaction(Long userId, Long transactionId) {
        Transaction existing = getOwnedTransaction(userId, transactionId);
        Account account = getAccount(existing.getAccountId());
        revertAccountBalance(account, existing.getType(), existing.getAmount());
        accountRepository.save(account);
        transactionRepository.deleteById(transactionId);
    }

    public TransactionResponse getTransaction(Long userId, Long transactionId) {
        return transactionMapper.toResponse(getOwnedTransaction(userId, transactionId));
    }

    public List<TransactionResponse> listTransactions(Long userId, Long accountId, Long categoryId) {
        List<Transaction> transactions;
        if (accountId != null) {
            transactions = transactionRepository.findByUserIdAndAccountId(userId, accountId);
        } else if (categoryId != null) {
            transactions = transactionRepository.findByUserIdAndCategoryId(userId, categoryId);
        } else {
            transactions = transactionRepository.findByUserId(userId);
        }

        return transactions.stream().map(transactionMapper::toResponse).toList();
    }

    private Transaction getOwnedTransaction(Long userId, Long transactionId) {
        Transaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new NotFoundException("Transaction not found"));
        if (!transaction.getUserId().equals(userId)) {
            throw new NotFoundException("Transaction not found");
        }
        return transaction;
    }

    private Account getAccount(Long accountId) {
        return accountRepository.findById(accountId)
                .orElseThrow(() -> new NotFoundException("Account not found"));
    }

    private Category getCategory(Long categoryId) {
        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new NotFoundException("Category not found"));
    }

    private void applyAccountBalance(Account account, Transaction.TransactionType type, BigDecimal amount) {
        if (type == Transaction.TransactionType.INCOME) {
            account.setBalance(account.getBalance().add(amount));
        } else {
            account.setBalance(account.getBalance().subtract(amount));
        }
    }

    private void revertAccountBalance(Account account, Transaction.TransactionType type, BigDecimal amount) {
        if (type == Transaction.TransactionType.INCOME) {
            account.setBalance(account.getBalance().subtract(amount));
        } else {
            account.setBalance(account.getBalance().add(amount));
        }
    }
}
