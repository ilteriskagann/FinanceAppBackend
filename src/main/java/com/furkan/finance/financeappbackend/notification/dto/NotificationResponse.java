package com.furkan.finance.financeappbackend.notification.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class NotificationResponse {
    private String message;
    private LocalDateTime timestamp;
    private boolean read;
}