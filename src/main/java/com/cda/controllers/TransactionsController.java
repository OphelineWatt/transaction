package com.cda.controllers;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cda.dtos.TransactionsRequestDTO;
import com.cda.dtos.TransactionsResponseDTO;
import com.cda.dtos.ValidationTransactionRequestDTO;
import com.cda.entities.Transactions;
import com.cda.entities.Users;
import com.cda.enums.TransactionCategory;
import com.cda.enums.TransactionType;
import com.cda.services.TransactionsService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionsController {
    private final TransactionsService transactionsService;

    @PostMapping
    public ResponseEntity<Integer> create(@RequestBody TransactionsRequestDTO tx) {
        Transactions newTransaction = transactionsService.create(tx);
        return new ResponseEntity<>(newTransaction.getId(), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> update(@PathVariable Integer id, @RequestBody TransactionsRequestDTO tx) {
        transactionsService.update(id, tx);
        return ResponseEntity.ok("Transaction mise à jour avec succès");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        transactionsService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/validate")
    public ResponseEntity<TransactionsResponseDTO> validate(@PathVariable Integer id, @RequestBody ValidationTransactionRequestDTO request) {
        return ResponseEntity.ok(transactionsService.validate(id, request));
    }

    @GetMapping
    public ResponseEntity<List<TransactionsResponseDTO>> getAll(
            @RequestParam(required = false) TransactionType type,
            @RequestParam(required = false) TransactionCategory category,
            @RequestParam(required = false) @DateTimeFormat(pattern = "dd/MM/yyyy") LocalDate start,
            @RequestParam(required = false) @DateTimeFormat(pattern = "dd/MM/yyyy") LocalDate end) {
        return ResponseEntity.ok(transactionsService.getAll(type, category, start, end));
    }
}
