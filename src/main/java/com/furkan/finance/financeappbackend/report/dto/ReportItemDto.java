package com.furkan.finance.financeappbackend.report.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReportItemDto {
    private String label;
    private double value;
    private String type; // örnek: "income", "expense", "savings"
}