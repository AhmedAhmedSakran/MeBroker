package com.thewinnersolutions.mebroker.user_service.domain.repository;

import com.thewinnersolutions.mebroker.user_service.domain.entity.UserOTP;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserOTPRepository extends JpaRepository<UserOTP, Integer> {

    // Search by OTPs for a specific user
    List<UserOTP> findByUserUserId(Long userId);

    // Search for active OTPs for a specific user
    List<UserOTP> findByUserUserIdAndIsUsedFalse(Long userId);

    // Search OTPs by type
    List<UserOTP> findByUserUserIdAndOtpType(Long userId, UserOTP.OTPType otpType);

    // Search active OTPs by type
    List<UserOTP> findByUserUserIdAndOtpTypeAndIsUsedFalse(Long userId, UserOTP.OTPType otpType);

    // Search with a specific OTP
    Optional<UserOTP> findByUserUserIdAndOtpCodeAndOtpType(Long userId, String otpCode, UserOTP.OTPType otpType);

    // Search with expired OTPs
    List<UserOTP> findByExpiresAtBefore(LocalDateTime dateTime);

    // Search by used OTPs
    List<UserOTP> findByIsUsedTrue();

    // Number of OTP attempts used
    @Query("SELECT SUM(o.attemptCount) FROM UserOTP o WHERE o.user.userId = :userId AND o.otpType = :otpType AND o.createdAt >= :since")
    Integer sumAttemptCountByUserAndTypeSince(
            @Param("userId") Long userId,
            @Param("otpType") UserOTP.OTPType otpType,
            @Param("since") LocalDateTime since);

    // Disable all previous OTPs for a user
    @Modifying
    @Transactional
    @Query("UPDATE UserOTP o SET o.isUsed = true WHERE o.user.userId = :userId AND o.otpType = :otpType AND o.isUsed = false")
    int invalidatePreviousOtps(@Param("userId") Long userId, @Param("otpType") UserOTP.OTPType otpType);

    @Modifying
    @Query("DELETE FROM UserOTP o WHERE o.user.id = :userId AND o.expiryTime < :now")
    void deleteAllExpiredOTPToSpecificUser(LocalDateTime now, Long userId);

    // Delete expired OTPs
    @Modifying
    @Transactional
    @Query("DELETE FROM UserOTP o WHERE o.expiresAt < :currentTime")
    int deleteAllExpiredOTPToAllUser(@Param("currentTime") LocalDateTime currentTime);

    // Increase the attempts counter
    @Modifying
    @Transactional
    @Query("UPDATE UserOTP o SET o.attemptCount = o.attemptCount + 1 WHERE o.otpId = :otpId")
    int incrementAttemptCount(@Param("otpId") Integer otpId);

    /**
     * Finds a valid (not used, not expired) OTP for a specific user and type.
     *
     * @param userId  the user ID
     * @param otpCode the OTP code
     * @param otpType the type of OTP
     * @param now     current time to check expiry
     * @return Optional of UserOTP if found
     */
    @Query("SELECT o FROM UserOTP o " +
            "WHERE o.user.id = :userId " +
            "AND o.otpCode = :otpCode " +
            "AND o.otpType = :otpType " +
            "AND o.used = false " +
            "AND o.expiryTime >= :now")
    Optional<UserOTP> findValidOTP(Long userId, String otpCode, UserOTP.OTPType otpType, LocalDateTime now);

    // Get the latest OTP for a specific type
    Optional<UserOTP> findTopByUserIdAndOtpTypeOrderByExpiryTimeDesc(Long userId, UserOTP.OTPType otpType);

    // Check if a new OTP can be requested (rate limiting)
    @Query("SELECT CASE WHEN COUNT(o) > 0 THEN true ELSE false END FROM UserOTP o " +
            "WHERE o.user.id = :userId AND o.otpType = :otpType AND o.createdAt >= :since")
    boolean existsRecentOTP(Long userId, UserOTP.OTPType otpType, LocalDateTime since);

}