package com.Finch.FinchAPI.dto.dashboard;

public class DashboardResponse {
    private double totalIncome;
    private double totalExpense;
    private int transactionCount;
    private int budgetCount;

    public DashboardResponse() {
    }

    public DashboardResponse(double totalIncome, double totalExpense, int transactionCount, int budgetCount) {
        this.totalIncome = totalIncome;
        this.totalExpense = totalExpense;
        this.transactionCount = transactionCount;
        this.budgetCount = budgetCount;
    }

    public double getTotalIncome() {
        return totalIncome;
    }

    public void setTotalIncome(double totalIncome) {
        this.totalIncome = totalIncome;
    }

    public double getTotalExpense() {
        return totalExpense;
    }

    public void setTotalExpense(double totalExpense) {
        this.totalExpense = totalExpense;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public void setTransactionCount(int transactionCount) {
        this.transactionCount = transactionCount;
    }

    public int getBudgetCount() {
        return budgetCount;
    }

    public void setBudgetCount(int budgetCount) {
        this.budgetCount = budgetCount;
    }
}
