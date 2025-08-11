package com.furkan.finance.financeappbackend.budget.controller;

import com.furkan.finance.financeappbackend.budget.dto.BudgetGoalRequest;
import com.furkan.finance.financeappbackend.budget.dto.BudgetGoalResponse;
import com.furkan.finance.financeappbackend.budget.dto.SuggestionResponse;
import com.furkan.finance.financeappbackend.budget.service.BudgetService;
import com.furkan.finance.financeappbackend.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/budget")
@RequiredArgsConstructor
public class BudgetController {

    private final BudgetService budgetService;
    private final JwtUtil jwtUtil;

    @PostMapping("/goals")
    public ResponseEntity<Void> setGoal(@RequestBody BudgetGoalRequest request,
                                        @RequestHeader("Authorization") String token) {
        String email = jwtUtil.extractEmail(token.replace("Bearer ", ""));
        budgetService.setGoal(email, request);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/goals")
    public ResponseEntity<BudgetGoalResponse> getGoal(@RequestParam String period,
                                                      @RequestHeader("Authorization") String token) {
        String email = jwtUtil.extractEmail(token.replace("Bearer ", ""));
        return ResponseEntity.ok(budgetService.getGoal(email, period));
    }

    @GetMapping("/suggestions")
    public ResponseEntity<List<SuggestionResponse>> getSuggestions(@RequestHeader("Authorization") String token) {
        String email = jwtUtil.extractEmail(token.replace("Bearer ", ""));
        return ResponseEntity.ok(budgetService.getSuggestions(email));
    }
}