package com.thewinnersolutions.mebroker.user_service.service.interfaces;

import java.util.Optional;
import com.thewinnersolutions.mebroker.user_service.domain.entity.UserOTP;

public interface OTPService {

    /**
     * Generates and saves a new OTP for the given user and type.
     */
    UserOTP createOTP(Long userId, UserOTP.OTPType otpType);

    /**
     * Verifies that an OTP code is valid and not expired for the user and OTP type.
     */
    boolean verifyOTP(Long userId, String otpCode, UserOTP.OTPType otpType);

    /**
     * Deletes expired OTPs or all OTPs of a user.
     */
    void cleanupExpiredOTPs(Long userId);

    /**
     * Retrieves the most recent OTP of a specific type for a user.
     */
    Optional<UserOTP> getLatestOTP(Long userId, UserOTP.OTPType otpType);

    /**
     * Marks an OTP as used once it’s successfully verified.
     */
    void markOTPAsUsed(UserOTP otp);

    /**
     * Validates if the user is allowed to request another OTP (e.g., rate
     * limiting).
     */
    boolean canRequestNewOTP(Long userId, UserOTP.OTPType otpType);

}