package com.Finch.FinchAPI.controllers;

import com.Finch.FinchAPI.dto.transaction.CreateTransactionRequest;
import com.Finch.FinchAPI.dto.transaction.TransactionResponse;
import com.Finch.FinchAPI.dto.transaction.UpdateTransactionRequest;
import com.Finch.FinchAPI.services.TransactionService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public ResponseEntity<TransactionResponse> createTransaction(
            @RequestAttribute("authenticatedUserId") Long userId,
            @RequestBody CreateTransactionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(transactionService.createTransaction(userId, request));
    }

    @PutMapping("/{transactionId}")
    public ResponseEntity<TransactionResponse> updateTransaction(
            @RequestAttribute("authenticatedUserId") Long userId,
            @PathVariable Long transactionId,
            @RequestBody UpdateTransactionRequest request) {
        return ResponseEntity.ok(transactionService.updateTransaction(userId, transactionId, request));
    }

    @DeleteMapping("/{transactionId}")
    public ResponseEntity<Void> deleteTransaction(
            @RequestAttribute("authenticatedUserId") Long userId,
            @PathVariable Long transactionId) {
        transactionService.deleteTransaction(userId, transactionId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{transactionId}")
    public ResponseEntity<TransactionResponse> getTransaction(
            @RequestAttribute("authenticatedUserId") Long userId,
            @PathVariable Long transactionId) {
        return ResponseEntity.ok(transactionService.getTransaction(userId, transactionId));
    }

    @GetMapping
    public ResponseEntity<List<TransactionResponse>> listTransactions(
            @RequestAttribute("authenticatedUserId") Long userId,
            @RequestParam(required = false) Long accountId,
            @RequestParam(required = false) Long categoryId) {
        return ResponseEntity.ok(transactionService.listTransactions(userId, accountId, categoryId));
    }
}
