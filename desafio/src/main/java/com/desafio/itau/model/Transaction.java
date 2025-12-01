package com.desafio.itau.model;

import java.time.OffsetDateTime;

public class Transaction {
    private double valor;
    private OffsetDateTime dataHora;

    public Transaction(final double valor, final OffsetDateTime dataHora){
        this.valor = valor;
        this.dataHora = dataHora;
    }

    public double getValor() {
        return valor;
    }

    public OffsetDateTime getDataHora() {
        return dataHora;
    }

    public void clear(Transaction transaction) {
        transaction.add(transaction);
    }

    public void add(Transaction transaction) {
        transaction.clear(transaction);
        
    }
 


}