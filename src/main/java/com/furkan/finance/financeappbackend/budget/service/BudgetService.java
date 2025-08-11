package com.furkan.finance.financeappbackend.budget.service;

import com.furkan.finance.financeappbackend.budget.dto.BudgetGoalRequest;
import com.furkan.finance.financeappbackend.budget.dto.BudgetGoalResponse;
import com.furkan.finance.financeappbackend.budget.dto.SuggestionResponse;
import com.furkan.finance.financeappbackend.budget.model.BudgetGoal;
import com.furkan.finance.financeappbackend.budget.model.BudgetSuggestion;
import com.furkan.finance.financeappbackend.budget.repository.BudgetGoalRepository;
import com.furkan.finance.financeappbackend.budget.repository.BudgetSuggestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BudgetService {

    private final BudgetGoalRepository goalRepository;
    private final BudgetSuggestionRepository suggestionRepository;

    public void setGoal(String userEmail, BudgetGoalRequest request) {
        BudgetGoal goal = new BudgetGoal(null, userEmail, request.getPeriod(), request.getTargetAmount());
        goalRepository.save(goal);
    }

    public BudgetGoalResponse getGoal(String userEmail, String period) {
        return goalRepository.findByUserEmailAndPeriod(userEmail, period)
                .map(goal -> new BudgetGoalResponse(goal.getPeriod(), goal.getTargetAmount()))
                .orElse(new BudgetGoalResponse(period, 0));
    }

    public List<SuggestionResponse> getSuggestions(String userEmail) {
        return suggestionRepository.findByUserEmail(userEmail)
                .stream()
                .map(s -> new SuggestionResponse(s.getMessage()))
                .toList();
    }

    public void addSuggestion(String userEmail, String message) {
        suggestionRepository.save(new BudgetSuggestion(null, userEmail, message));
    }
}