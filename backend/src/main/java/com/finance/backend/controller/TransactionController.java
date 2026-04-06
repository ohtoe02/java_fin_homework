package com.finance.backend.controller;

import com.finance.backend.dto.TransactionDto;
import com.finance.backend.dto.TransactionSummaryDto;
import com.finance.backend.model.OperationType;
import com.finance.backend.service.TransactionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
@Slf4j
public class TransactionController {

    private final TransactionService transactionService;

    @GetMapping
    public ResponseEntity<List<TransactionDto>> getTransactions(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(required = false) OperationType type,
            @RequestParam(required = false) Long categoryId) {
        log.info("Fetching transactions with filters");
        return ResponseEntity.ok(transactionService.getMyTransactions(startDate, endDate, type, categoryId));
    }

    @GetMapping("/summary")
    public ResponseEntity<TransactionSummaryDto> getSummary(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        log.info("Fetching transaction summary");
        return ResponseEntity.ok(transactionService.getSummary(startDate, endDate));
    }

    @PostMapping
    public ResponseEntity<TransactionDto> create(@RequestBody TransactionDto dto) {
        log.info("Creating transaction");
        return ResponseEntity.ok(transactionService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TransactionDto> update(@PathVariable Long id, @RequestBody TransactionDto dto) {
        log.info("Updating transaction {}", id);
        return ResponseEntity.ok(transactionService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("Deleting transaction {}", id);
        transactionService.delete(id);
        return ResponseEntity.ok().build();
    }
}
