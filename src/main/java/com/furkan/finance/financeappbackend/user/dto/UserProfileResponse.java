package com.furkan.finance.financeappbackend.user.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserProfileResponse {
    private String fullName;
    private String preferredCurrency;
    private boolean emailVerified;
}