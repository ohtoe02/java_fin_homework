package com.finance.backend.service;

import com.finance.backend.dto.TransactionDto;
import com.finance.backend.dto.TransactionSummaryDto;
import com.finance.backend.model.Category;
import com.finance.backend.model.OperationType;
import com.finance.backend.model.Transaction;
import com.finance.backend.model.User;
import com.finance.backend.repository.CategoryRepository;
import com.finance.backend.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final CategoryRepository categoryRepository;
    private final UserService userService;

    public List<TransactionDto> getMyTransactions(LocalDate startDate, LocalDate endDate, OperationType type, Long categoryId) {
        User user = userService.getCurrentUser();
        
        return transactionRepository.findAll().stream()
                .filter(t -> t.getUser().getId().equals(user.getId()))
                .filter(t -> startDate == null || !t.getDate().isBefore(startDate))
                .filter(t -> endDate == null || !t.getDate().isAfter(endDate))
                .filter(t -> type == null || t.getType() == type)
                .filter(t -> categoryId == null || t.getCategory().getId().equals(categoryId))
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public TransactionSummaryDto getSummary(LocalDate startDate, LocalDate endDate) {
        List<TransactionDto> transactions = getMyTransactions(startDate, endDate, null, null);
        
        BigDecimal totalIncome = transactions.stream()
                .filter(t -> t.getType() == OperationType.INCOME)
                .map(TransactionDto::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
                
        BigDecimal totalExpense = transactions.stream()
                .filter(t -> t.getType() == OperationType.EXPENSE)
                .map(TransactionDto::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
                
        BigDecimal balance = totalIncome.subtract(totalExpense);
        
        return TransactionSummaryDto.builder()
                .totalIncome(totalIncome)
                .totalExpense(totalExpense)
                .balance(balance)
                .build();
    }

    public TransactionDto create(TransactionDto dto) {
        User user = userService.getCurrentUser();
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));

        Transaction transaction = Transaction.builder()
                .amount(dto.getAmount())
                .date(dto.getDate())
                .type(dto.getType())
                .description(dto.getDescription())
                .user(user)
                .category(category)
                .build();
                
        return mapToDto(transactionRepository.save(transaction));
    }

    public TransactionDto update(Long id, TransactionDto dto) {
        User user = userService.getCurrentUser();
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Transaction not found"));
                
        if (!transaction.getUser().getId().equals(user.getId())) {
            throw new IllegalArgumentException("Access denied");
        }
        
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));

        transaction.setAmount(dto.getAmount());
        transaction.setDate(dto.getDate());
        transaction.setType(dto.getType());
        transaction.setDescription(dto.getDescription());
        transaction.setCategory(category);
        
        return mapToDto(transactionRepository.save(transaction));
    }

    public void delete(Long id) {
        User user = userService.getCurrentUser();
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Transaction not found"));
                
        if (!transaction.getUser().getId().equals(user.getId())) {
            throw new IllegalArgumentException("Access denied");
        }
        
        transactionRepository.deleteById(id);
    }

    private TransactionDto mapToDto(Transaction t) {
        return TransactionDto.builder()
                .id(t.getId())
                .amount(t.getAmount())
                .date(t.getDate())
                .type(t.getType())
                .description(t.getDescription())
                .categoryId(t.getCategory().getId())
                .categoryName(t.getCategory().getName())
                .userId(t.getUser().getId())
                .build();
    }
}
