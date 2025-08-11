package com.furkan.finance.financeappbackend.bank.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class BankTransactionRequest {
    private String description;
    private double amount;
    private LocalDate date;
    private String category;
}