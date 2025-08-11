package com.furkan.finance.financeappbackend.user.service;

import com.furkan.finance.financeappbackend.user.dto.UpdateProfileRequest;
import com.furkan.finance.financeappbackend.user.dto.UserProfileResponse;
import com.furkan.finance.financeappbackend.user.model.UserProfile;
import com.furkan.finance.financeappbackend.user.repository.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserProfileRepository profileRepository;

    public UserProfileResponse getProfile(String email) {
        var profile = profileRepository.findById(email)
                .orElse(new UserProfile(email, "Yeni Kullanıcı", "TRY", false));
        return new UserProfileResponse(profile.getFullName(), profile.getPreferredCurrency(), profile.isEmailVerified());
    }

    public void updateProfile(String email, UpdateProfileRequest request) {
        var profile = profileRepository.findById(email)
                .orElse(new UserProfile(email, request.getFullName(), request.getPreferredCurrency(), false));
        profile.setFullName(request.getFullName());
        profile.setPreferredCurrency(request.getPreferredCurrency());
        profileRepository.save(profile);
    }

    public void verifyEmail(String email) {
        var profile = profileRepository.findById(email).orElse(null);
        if (profile != null) {
            profile.setEmailVerified(true);
            profileRepository.save(profile);
        }
    }
}