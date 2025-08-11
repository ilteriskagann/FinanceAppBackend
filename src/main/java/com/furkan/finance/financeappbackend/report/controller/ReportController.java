package com.furkan.finance.financeappbackend.report.controller;

import com.furkan.finance.financeappbackend.report.dto.MonthlyReportResponse;
import com.furkan.finance.financeappbackend.report.dto.ReportItemDto;
import com.furkan.finance.financeappbackend.report.entity.ReportEntity;
import com.furkan.finance.financeappbackend.report.service.ReportService;
import com.furkan.finance.financeappbackend.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/report")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;
    private final JwtUtil jwtUtil;

    // ✅ Aylık performans raporu (gelir/gider/hedef)
    @GetMapping("/monthly")
    public ResponseEntity<MonthlyReportResponse> getMonthlyReport(@RequestParam int year,
                                                                  @RequestParam int month,
                                                                  @RequestHeader("Authorization") String token) {
        String email = jwtUtil.extractEmail(token.replace("Bearer ", ""));
        MonthlyReportResponse response = reportService.generateMonthlyReport(email, year, month);
        return ResponseEntity.ok(response);
    }

    // ✅ Frontend'den gelen reportData'yı kaydeder
    @PostMapping("/save")
    public ResponseEntity<Void> saveReport(@RequestBody List<ReportItemDto> reportItems,
                                           @RequestHeader("Authorization") String token) {
        String email = jwtUtil.extractEmail(token.replace("Bearer ", ""));
        reportService.saveReportItems(email, reportItems);
        return ResponseEntity.ok().build();
    }

    // ✅ Belirli yıl ve ay için reportData'yı listeler
    @GetMapping
    public ResponseEntity<List<ReportEntity>> getReports(@RequestParam int year,
                                                         @RequestParam int month,
                                                         @RequestHeader("Authorization") String token) {
        String email = jwtUtil.extractEmail(token.replace("Bearer ", ""));
        List<ReportEntity> reports = reportService.getReportsByMonth(email, year, month);
        return ResponseEntity.ok(reports);
    }
}