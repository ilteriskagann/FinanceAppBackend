package com.furkan.finance.financeappbackend.transaction.controller;

import com.furkan.finance.financeappbackend.transaction.dto.TransactionRequest;
import com.furkan.finance.financeappbackend.transaction.dto.TransactionResponse;
import com.furkan.finance.financeappbackend.transaction.service.TransactionService;
import com.furkan.finance.financeappbackend.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;
    private final JwtUtil jwtUtil;

    @PostMapping
    public ResponseEntity<Void> addTransaction(@RequestBody TransactionRequest request,
                                               @RequestHeader("Authorization") String token) {
        String email = jwtUtil.extractEmail(token.replace("Bearer ", ""));
        transactionService.addTransaction(request, email);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<TransactionResponse>> getTransactions(@RequestHeader("Authorization") String token) {
        String email = jwtUtil.extractEmail(token.replace("Bearer ", ""));
        return ResponseEntity.ok(transactionService.getUserTransactions(email));
    }
}