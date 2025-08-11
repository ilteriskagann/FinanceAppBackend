package com.furkan.finance.financeappbackend.notification.repository;

import com.furkan.finance.financeappbackend.notification.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByUserEmailOrderByTimestampDesc(String userEmail);
}