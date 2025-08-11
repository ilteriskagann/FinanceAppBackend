package com.furkan.finance.financeappbackend.user.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserProfile {

    @Id
    private String email; // JWT ile eşleşecek

    private String fullName;
    private String preferredCurrency;
    private boolean emailVerified;
}