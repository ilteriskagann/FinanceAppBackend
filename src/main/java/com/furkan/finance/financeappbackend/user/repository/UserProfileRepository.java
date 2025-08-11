package com.furkan.finance.financeappbackend.user.repository;

import com.furkan.finance.financeappbackend.user.model.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserProfileRepository extends JpaRepository<UserProfile, String> {
}