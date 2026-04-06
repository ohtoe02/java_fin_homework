package com.finance.backend.dto;

import com.finance.backend.model.OperationType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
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
