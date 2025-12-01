package com.desafio.itau.controller;

import java.time.OffsetDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.desafio.itau.DTOs.TransactionRequest;
import com.desafio.itau.Service.TransactionService;
import com.desafio.itau.model.Transaction;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/transactions") // Define o caminho base da API: /transactions
public class TransactionController {

    private final TransactionService transactionService;

    // Injeção de dependência via construtor
    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

   
    @PostMapping
    public ResponseEntity<Void> createTransaction(@RequestBody @Valid TransactionRequest request) {

        OffsetDateTime now = OffsetDateTime.now();

        if (request.getDataHora().isAfter(now)) {
            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).build();
        }
        
        if (request.getValor() < 0.0) {
            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).build();
        }

        Transaction transaction = new Transaction(request.getValor(), request.getDataHora());
        transactionService.addTransaction(transaction);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping
    public ResponseEntity<Void> DeleteTransactions(Transaction transaction) {
        transactionService.clearTransactions();

        return ResponseEntity.ok().build();
    }
}