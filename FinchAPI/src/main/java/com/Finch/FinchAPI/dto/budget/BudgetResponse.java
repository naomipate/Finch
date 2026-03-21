package com.Finch.FinchAPI.dto.budget;

public class BudgetResponse {
    private Long id;
    private String name;
    private double amount;
    private Long categoryId;
    private String month;
    private double spent;
    private double remaining;

    public BudgetResponse() {
    }

    public BudgetResponse(Long id, String name, double amount, Long categoryId, String month, double spent, double remaining) {
        this.id = id;
        this.name = name;
        this.amount = amount;
        this.categoryId = categoryId;
        this.month = month;
        this.spent = spent;
        this.remaining = remaining;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public double getSpent() {
        return spent;
    }

    public void setSpent(double spent) {
        this.spent = spent;
    }

    public double getRemaining() {
        return remaining;
    }

    public void setRemaining(double remaining) {
        this.remaining = remaining;
    }
}
