package com.furkan.finance.financeappbackend.report.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BudgetPerformance {
    private double targetAmount;
    private double actualExpense;
    private double difference;
    private boolean isOverBudget;
}