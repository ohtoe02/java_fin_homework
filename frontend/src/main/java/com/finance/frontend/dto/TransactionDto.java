package com.finance.frontend.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TransactionDto {
    private Long id;
    private BigDecimal amount;
    private LocalDate date;
    private OperationType type;
    private String description;
    private Long categoryId;
    private String categoryName;
    private Long userId;

    public TransactionDto() {}

    public TransactionDto(Long id, BigDecimal amount, LocalDate date, OperationType type, String description, Long categoryId, String categoryName, Long userId) {
        this.id = id;
        this.amount = amount;
        this.date = date;
        this.type = type;
        this.description = description;
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.userId = userId;
    }

    public static TransactionDtoBuilder builder() {
        return new TransactionDtoBuilder();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public OperationType getType() { return type; }
    public void setType(OperationType type) { this.type = type; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }
    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public static class TransactionDtoBuilder {
        private Long id;
        private BigDecimal amount;
        private LocalDate date;
        private OperationType type;
        private String description;
        private Long categoryId;
        private String categoryName;
        private Long userId;

        public TransactionDtoBuilder id(Long id) { this.id = id; return this; }
        public TransactionDtoBuilder amount(BigDecimal amount) { this.amount = amount; return this; }
        public TransactionDtoBuilder date(LocalDate date) { this.date = date; return this; }
        public TransactionDtoBuilder type(OperationType type) { this.type = type; return this; }
        public TransactionDtoBuilder description(String description) { this.description = description; return this; }
        public TransactionDtoBuilder categoryId(Long categoryId) { this.categoryId = categoryId; return this; }
        public TransactionDtoBuilder categoryName(String categoryName) { this.categoryName = categoryName; return this; }
        public TransactionDtoBuilder userId(Long userId) { this.userId = userId; return this; }
        public TransactionDto build() {
            return new TransactionDto(id, amount, date, type, description, categoryId, categoryName, userId);
        }
    }
}
