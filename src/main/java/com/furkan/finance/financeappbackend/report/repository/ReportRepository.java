package com.furkan.finance.financeappbackend.report.repository;

import com.furkan.finance.financeappbackend.report.entity.ReportEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReportRepository extends JpaRepository<ReportEntity, Long> {

    List<ReportEntity> findByEmailAndYearAndMonth(String email, int year, int month);
}