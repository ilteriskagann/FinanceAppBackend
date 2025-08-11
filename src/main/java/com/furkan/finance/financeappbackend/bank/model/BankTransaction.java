package com.furkan.finance.financeappbackend.bank.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BankTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userEmail;
    private String description;
    private double amount;
    private LocalDate date;
    private String category; // örn: "market", "fatura", "gelir"
}