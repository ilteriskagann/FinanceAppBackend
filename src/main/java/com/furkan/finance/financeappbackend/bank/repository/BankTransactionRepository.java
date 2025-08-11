package com.furkan.finance.financeappbackend.bank.repository;

import com.furkan.finance.financeappbackend.bank.model.BankTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BankTransactionRepository extends JpaRepository<BankTransaction, Long> {
    List<BankTransaction> findByUserEmail(String userEmail);
}