package com.furkan.finance.financeappbackend.budget.dto;

import lombok.Data;

@Data
public class BudgetGoalRequest {
    private String period;
    private double targetAmount;
}