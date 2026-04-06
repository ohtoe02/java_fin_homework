package com.finance.backend.dto;

import com.finance.backend.model.OperationType;
import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
public class TransactionDto {
    private Long id;
    private BigDecimal amount;
    private LocalDate date;
    private OperationType type;
    private String description;
    private Long categoryId;
    private String categoryName;
    private Long userId;
}
