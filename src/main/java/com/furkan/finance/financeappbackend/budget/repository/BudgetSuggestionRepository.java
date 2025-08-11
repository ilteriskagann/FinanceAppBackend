package com.furkan.finance.financeappbackend.budget.repository;

import com.furkan.finance.financeappbackend.budget.model.BudgetSuggestion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BudgetSuggestionRepository extends JpaRepository<BudgetSuggestion, Long> {
    List<BudgetSuggestion> findByUserEmail(String userEmail);
}