package com.furkan.finance.financeappbackend.report.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class MonthlyReportResponse {
    private double totalIncome;
    private double totalExpense;
    private List<CategorySummary> categorySummaries;
    private BudgetPerformance budgetPerformance;
}