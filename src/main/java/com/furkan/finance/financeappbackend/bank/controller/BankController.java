package com.furkan.finance.financeappbackend.bank.controller;

import com.furkan.finance.financeappbackend.bank.dto.BankTransactionRequest;
import com.furkan.finance.financeappbackend.bank.dto.BankTransactionResponse;
import com.furkan.finance.financeappbackend.bank.service.BankService;
import com.furkan.finance.financeappbackend.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bank")
@RequiredArgsConstructor
public class BankController {

    private final BankService bankService;
    private final JwtUtil jwtUtil;

    @PostMapping("/transactions")
    public ResponseEntity<Void> saveTransaction(@RequestBody BankTransactionRequest request,
                                                @RequestHeader("Authorization") String token) {
        String email = jwtUtil.extractEmail(token.replace("Bearer ", ""));
        bankService.saveTransaction(email, request);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/transactions")
    public ResponseEntity<List<BankTransactionResponse>> getTransactions(@RequestHeader("Authorization") String token) {
        String email = jwtUtil.extractEmail(token.replace("Bearer ", ""));
        return ResponseEntity.ok(bankService.getTransactions(email));
    }
}