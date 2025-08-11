package com.furkan.finance.financeappbackend.bank.service;

import com.furkan.finance.financeappbackend.bank.dto.BankTransactionRequest;
import com.furkan.finance.financeappbackend.bank.dto.BankTransactionResponse;
import com.furkan.finance.financeappbackend.bank.model.BankTransaction;
import com.furkan.finance.financeappbackend.bank.repository.BankTransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BankService {

    private final BankTransactionRepository transactionRepository;

    public void saveTransaction(String userEmail, BankTransactionRequest request) {
        BankTransaction tx = new BankTransaction(null, userEmail, request.getDescription(),
                request.getAmount(), request.getDate(), request.getCategory());
        transactionRepository.save(tx);
    }

    public List<BankTransactionResponse> getTransactions(String userEmail) {
        return transactionRepository.findByUserEmail(userEmail)
                .stream()
                .map(tx -> new BankTransactionResponse(tx.getDescription(), tx.getAmount(), tx.getDate(), tx.getCategory()))
                .toList();
    }
}