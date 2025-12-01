package com.desafio.itau.controller;

import java.util.DoubleSummaryStatistics;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.desafio.itau.Service.TransactionService;
import com.desafio.itau.model.Statistics;

@RestController
@RequestMapping("/Statistics")
public class StatisticsController {
    private final TransactionService transactionService;

public StatisticsController(TransactionService transactionService){
     this.transactionService = transactionService;
}

@GetMapping
    public ResponseEntity<Statistics> getStatistics() {

        // 1. Calcula as estatísticas no Service
        DoubleSummaryStatistics stats = transactionService.getStatistics();

        // 2. Converte o resultado para o DTO de resposta
        Statistics response = new Statistics(stats);

        // Retorna 200 OK com o corpo JSON
        return ResponseEntity.ok(response);
    }
}