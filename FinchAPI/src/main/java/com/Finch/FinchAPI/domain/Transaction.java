package com.Finch.FinchAPI.domain;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Transaction {
    public enum TransactionType {
        INCOME,
        EXPENSE
    }

    private Long id;
    private Long userId;
    private Long accountId;
    private Long categoryId;
    private String description;
    private BigDecimal amount;
    private LocalDate date;
    private TransactionType type;

    public Transaction() {
    }

    public Transaction(
            Long id,
            Long userId,
            Long accountId,
            Long categoryId,
            String description,
            BigDecimal amount,
            LocalDate date,
            TransactionType type) {
        this.id = id;
        this.userId = userId;
        this.accountId = accountId;
        this.categoryId = categoryId;
        this.description = description;
        this.amount = amount;
        this.date = date;
        this.type = type;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }
}
