package com.desafio.itau.DTOs;

import java.time.OffsetDateTime;

import jakarta.validation.constraints.NotNull;

public class TransactionRequest {
    @NotNull
    private  double valor;
    @NotNull
    private OffsetDateTime dataHora;        


    public TransactionRequest(final double valor, final OffsetDateTime dataHora){
        this.valor = valor;
        this.dataHora = dataHora;
    }
    


    public double getValor() {
        return valor;
    }


    public OffsetDateTime getDataHora() {
        return dataHora;
    }
    
    
    
}
