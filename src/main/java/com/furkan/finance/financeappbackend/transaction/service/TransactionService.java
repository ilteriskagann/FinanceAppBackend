package com.furkan.finance.financeappbackend.transaction.service;

import com.furkan.finance.financeappbackend.transaction.dto.TransactionRequest;
import com.furkan.finance.financeappbackend.transaction.dto.TransactionResponse;
import com.furkan.finance.financeappbackend.transaction.model.Transaction;
import com.furkan.finance.financeappbackend.transaction.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public void addTransaction(TransactionRequest request, String userEmail) {
        Transaction transaction = new Transaction();
        transaction.setUserEmail(userEmail);
        transaction.setTitle(request.getTitle());
        transaction.setAmount(request.getAmount());
        transaction.setCategory(request.getCategory());
        transaction.setDate(request.getDate());
        transaction.setIncome(request.isIncome());

        transactionRepository.save(transaction);
    }

    public List<TransactionResponse> getUserTransactions(String userEmail) {
        return transactionRepository.findByUserEmail(userEmail)
                .stream()
                .map(tx -> new TransactionResponse(
                        tx.getId(),
                        tx.getTitle(),
                        tx.getAmount(),
                        tx.getCategory(),
                        tx.getDate(),
                        tx.isIncome()
                ))
                .toList();
    }
}