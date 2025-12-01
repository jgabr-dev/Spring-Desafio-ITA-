package com.desafio.itau.Service;

import java.time.OffsetDateTime;
import java.util.DoubleSummaryStatistics;
import java.util.concurrent.ConcurrentLinkedQueue;

import org.springframework.stereotype.Service;

import com.desafio.itau.model.Transaction;
@Service
public class TransactionService {
    private final ConcurrentLinkedQueue <Transaction> transactions = new ConcurrentLinkedQueue<>();
    private static final long TIME_WINDOW_SECONDS = 60; 

  public void addTransaction(Transaction transaction) {
    transactions.add(transaction);
}

public void clearTransactions() {
   transactions.clear();
}

  public DoubleSummaryStatistics getStatistics() {
        OffsetDateTime cutoffTime = OffsetDateTime.now().minusSeconds(TIME_WINDOW_SECONDS);

        return transactions.stream()
                //.filter(t -> t.getDataHora().isAfter(cutoffTime)) // Filtra apenas transações dos últimos 60 segundos
                .mapToDouble(Transaction::getValor) // Mapeia a Stream para uma Stream de Double (os valores da transação)
                .summaryStatistics(); // Calcula as 5 estatísticas (count, sum, avg, min, max) de uma vez
    }

 
}
