package com.thewinnersolutions.mebroker.user_service.service.impl;

import java.time.LocalDateTime;
import com.thewinnersolutions.mebroker.user_service.domain.entity.User;
import com.thewinnersolutions.mebroker.user_service.domain.entity.UserOTP;
import com.thewinnersolutions.mebroker.user_service.domain.repository.UserOTPRepository;
import com.thewinnersolutions.mebroker.user_service.domain.repository.UserRepository;
import com.thewinnersolutions.mebroker.user_service.service.interfaces.OTPService;
import com.thewinnersolutions.mebroker.user_service.util.OTPUtil;
import org.springframework.stereotype.Service;
import java.util.Optional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OTPServiceImpl implements OTPService {

    private final UserRepository userRepository;
    private final UserOTPRepository userOTPRepository;

    @Override
    public UserOTP createOTP(Long userId, UserOTP.OTPType otpType) {

        String otpCode = OTPUtil.generateOTPCode(6);

        // First fetch the user from the database
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserOTP otp = UserOTP.builder()
                .user(user)
                .otpCode(otpCode)
                .otpType(otpType)
                .expiresAt(LocalDateTime.now().plusMinutes(5))
                .build();

        return userOTPRepository.save(otp);
    }

    @Override
    public boolean verifyOTP(Long userId, String otpCode, UserOTP.OTPType otpType) {
        Optional<UserOTP> otpOpt = userOTPRepository.findValidOTP(userId, otpCode, otpType, LocalDateTime.now());

        if (otpOpt.isPresent()) {
            markOTPAsUsed(otpOpt.get());
            return true;
        }
        return false;
    }

    @Override
    public void cleanupExpiredOTPs(Long userId) {
        userOTPRepository.deleteAllExpiredOTPToSpecificUser(LocalDateTime.now(), userId);
    }

    @Override
    public Optional<UserOTP> getLatestOTP(Long userId, UserOTP.OTPType otpType) {
        return userOTPRepository.findTopByUserIdAndOtpTypeOrderByExpiryTimeDesc(userId, otpType);
    }

    @Override
    public void markOTPAsUsed(UserOTP otp) {
        otp.setIsUsed(true);
        userOTPRepository.save(otp);
    }

    @Override
    public boolean canRequestNewOTP(Long userId, UserOTP.OTPType otpType) {
        LocalDateTime oneMinuteAgo = LocalDateTime.now().minusMinutes(1);
        return !userOTPRepository.existsRecentOTP(userId, otpType, oneMinuteAgo);
    }

}