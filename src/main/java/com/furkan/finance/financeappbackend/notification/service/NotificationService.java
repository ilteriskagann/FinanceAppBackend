package com.furkan.finance.financeappbackend.notification.service;

import com.furkan.finance.financeappbackend.notification.dto.NotificationResponse;
import com.furkan.finance.financeappbackend.notification.model.Notification;
import com.furkan.finance.financeappbackend.notification.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public void sendNotification(String userEmail, String message) {
        Notification notification = new Notification(null, userEmail, message, LocalDateTime.now(), false);
        notificationRepository.save(notification);
    }

    public List<NotificationResponse> getNotifications(String userEmail) {
        return notificationRepository.findByUserEmailOrderByTimestampDesc(userEmail)
                .stream()
                .map(n -> new NotificationResponse(n.getMessage(), n.getTimestamp(), n.isRead()))
                .toList();
    }
}