package com.furkan.finance.financeappbackend.bank.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class BankTransactionResponse {
    private String description;
    private double amount;
    private LocalDate date;
    private String category;
}