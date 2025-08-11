package com.furkan.finance.financeappbackend.transaction.dto;

import com.furkan.finance.financeappbackend.transaction.model.Category;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class TransactionResponse {
    private Long id;
    private String title;
    private double amount;
    private Category category;
    private LocalDate date;
    private boolean isIncome;
}