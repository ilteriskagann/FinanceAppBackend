package com.furkan.finance.financeappbackend.transaction.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userEmail; // JWT'den alınacak

    private String title;
    private double amount;

    @Enumerated(EnumType.STRING)
    private Category category;

    private LocalDate date;

    private boolean isIncome;
}