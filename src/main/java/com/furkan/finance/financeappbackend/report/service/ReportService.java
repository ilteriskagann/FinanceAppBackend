package com.furkan.finance.financeappbackend.report.service;

import com.furkan.finance.financeappbackend.bank.repository.BankTransactionRepository;
import com.furkan.finance.financeappbackend.budget.repository.BudgetGoalRepository;
import com.furkan.finance.financeappbackend.report.dto.*;
import com.furkan.finance.financeappbackend.report.entity.ReportEntity;
import com.furkan.finance.financeappbackend.report.repository.ReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final BankTransactionRepository transactionRepository;
    private final BudgetGoalRepository goalRepository;
    private final ReportRepository reportRepository;

    // ✅ Frontend'den gelen reportData'yı DB'ye kaydeder
    public void saveReportItems(String email, List<ReportItemDto> items) {
        LocalDate now = LocalDate.now();
        int year = now.getYear();
        int month = now.getMonthValue();

        List<ReportEntity> entities = items.stream()
                .map(dto -> ReportEntity.builder()
                        .email(email)
                        .label(dto.getLabel())
                        .value(dto.getValue())
                        .type(dto.getType())
                        .year(year)
                        .month(month)
                        .build())
                .toList();

        reportRepository.saveAll(entities);
    }

    // ✅ Belirli yıl ve ay için raporları DB'den çeker
    public List<ReportEntity> getReportsByMonth(String email, int year, int month) {
        return reportRepository.findByEmailAndYearAndMonth(email, year, month);
    }

    // ✅ Aylık gelir/gider performans raporu oluşturur
    public MonthlyReportResponse generateMonthlyReport(String userEmail, int year, int month) {
        var transactions = transactionRepository.findByUserEmail(userEmail).stream()
                .filter(tx -> tx.getDate().getYear() == year && tx.getDate().getMonthValue() == month)
                .toList();

        double income = transactions.stream()
                .filter(tx -> tx.getAmount() > 0)
                .mapToDouble(tx -> tx.getAmount())
                .sum();

        double expense = transactions.stream()
                .filter(tx -> tx.getAmount() < 0)
                .mapToDouble(tx -> Math.abs(tx.getAmount()))
                .sum();

        Map<String, Double> categoryMap = new HashMap<>();
        for (var tx : transactions) {
            categoryMap.merge(tx.getCategory(), Math.abs(tx.getAmount()), Double::sum);
        }

        List<CategorySummary> categorySummaries = categoryMap.entrySet().stream()
                .map(e -> new CategorySummary(e.getKey(), e.getValue()))
                .toList();

        var goalOpt = goalRepository.findByUserEmailAndPeriod(userEmail, "monthly");
        double target = goalOpt.map(g -> g.getTargetAmount()).orElse(0.0);
        double difference = target - expense;

        BudgetPerformance performance = new BudgetPerformance(
                target,
                expense,
                difference,
                expense > target
        );

        return new MonthlyReportResponse(income, expense, categorySummaries, performance);
    }
}