package com.furkan.finance.financeappbackend.auth.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppUser {

    @Id
    private String email;

    private String password;
    private String role; // örn: "USER"
}