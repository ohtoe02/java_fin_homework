package com.finance.backend.dto;

import com.finance.backend.model.OperationType;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CategoryDto {
    private Long id;
    private String name;
    private OperationType type;
}
