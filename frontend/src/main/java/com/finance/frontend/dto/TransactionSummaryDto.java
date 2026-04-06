package com.finance.frontend.dto;

import java.math.BigDecimal;

public class TransactionSummaryDto {
    private BigDecimal totalIncome;
    private BigDecimal totalExpense;
    private BigDecimal balance;

    public TransactionSummaryDto() {}

    public TransactionSummaryDto(BigDecimal totalIncome, BigDecimal totalExpense, BigDecimal balance) {
        this.totalIncome = totalIncome;
        this.totalExpense = totalExpense;
        this.balance = balance;
    }

    public static TransactionSummaryDtoBuilder builder() {
        return new TransactionSummaryDtoBuilder();
    }

    public BigDecimal getTotalIncome() { return totalIncome; }
    public void setTotalIncome(BigDecimal totalIncome) { this.totalIncome = totalIncome; }
    public BigDecimal getTotalExpense() { return totalExpense; }
    public void setTotalExpense(BigDecimal totalExpense) { this.totalExpense = totalExpense; }
    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }

    public static class TransactionSummaryDtoBuilder {
        private BigDecimal totalIncome;
        private BigDecimal totalExpense;
        private BigDecimal balance;

        public TransactionSummaryDtoBuilder totalIncome(BigDecimal totalIncome) { this.totalIncome = totalIncome; return this; }
        public TransactionSummaryDtoBuilder totalExpense(BigDecimal totalExpense) { this.totalExpense = totalExpense; return this; }
        public TransactionSummaryDtoBuilder balance(BigDecimal balance) { this.balance = balance; return this; }
        public TransactionSummaryDto build() {
            return new TransactionSummaryDto(totalIncome, totalExpense, balance);
        }
    }
}
