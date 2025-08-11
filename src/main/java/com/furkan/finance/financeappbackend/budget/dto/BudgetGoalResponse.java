package com.furkan.finance.financeappbackend.budget.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BudgetGoalResponse {
    private String period;
    private double targetAmount;
}