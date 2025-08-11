package com.furkan.finance.financeappbackend.budget.repository;

import com.furkan.finance.financeappbackend.budget.model.BudgetGoal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BudgetGoalRepository extends JpaRepository<BudgetGoal, Long> {
    Optional<BudgetGoal> findByUserEmailAndPeriod(String userEmail, String period);
}