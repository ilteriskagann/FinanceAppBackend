package com.furkan.finance.financeappbackend.user.dto;

import lombok.Data;

@Data
public class UpdateProfileRequest {
    private String fullName;
    private String preferredCurrency;
}