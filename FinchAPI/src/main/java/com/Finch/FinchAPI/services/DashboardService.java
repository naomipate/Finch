package com.Finch.FinchAPI.services;

import com.Finch.FinchAPI.domain.Transaction;
import com.Finch.FinchAPI.dto.dashboard.DashboardResponse;
import com.Finch.FinchAPI.repositories.BudgetRepository;
import com.Finch.FinchAPI.repositories.TransactionRepository;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {
    private final TransactionRepository transactionRepository;
    private final BudgetRepository budgetRepository;

    public DashboardService(TransactionRepository transactionRepository, BudgetRepository budgetRepository) {
        this.transactionRepository = transactionRepository;
        this.budgetRepository = budgetRepository;
    }

    public DashboardResponse getSummary(Long userId) {
        List<Transaction> transactions = transactionRepository.findByUserId(userId);
        BigDecimal income = transactions.stream()
                .filter(transaction -> transaction.getType() == Transaction.TransactionType.INCOME)
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal expense = transactions.stream()
                .filter(transaction -> transaction.getType() == Transaction.TransactionType.EXPENSE)
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new DashboardResponse(
                income.doubleValue(),
                expense.doubleValue(),
                transactions.size(),
                budgetRepository.findByUserId(userId).size());
    }
}
