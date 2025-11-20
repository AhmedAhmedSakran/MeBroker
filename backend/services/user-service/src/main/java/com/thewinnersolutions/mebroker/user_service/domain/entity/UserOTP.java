package com.thewinnersolutions.mebroker.user_service.domain.entity;

import lombok.*;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_otps")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = { "user", "createdByUser", "updatedByUser" })
public class UserOTP {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "otp_id")
    private Integer otpId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "otp_code", length = 10, nullable = false)
    private String otpCode;

    @Enumerated(EnumType.STRING)
    @Column(name = "otp_type", length = 50, nullable = false)
    private OTPType otpType;

    @Column(name = "expires_at", nullable = false)
    private LocalDateTime expiresAt;

    @Column(name = "is_used")
    private Boolean isUsed = false;

    @Column(name = "attempt_count")
    private Integer attemptCount = 0;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by", referencedColumnName = "user_id")
    private User createdByUser;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "updated_by", referencedColumnName = "user_id")
    private User updatedByUser;

    // Enum for OTP types
    public enum OTPType {
        // LOGIN,
        PHONE_VERIFICATION,
        EMAIL_VERIFICATION,
        PASSWORD_RESET,
        ACCOUNT_VERIFICATION
    }

    // Helper method to check if OTP is expired
    public boolean isExpired() {
        return LocalDateTime.now().isAfter(expiresAt);
    }

    // Helper method to check if OTP is valid
    public boolean isValid() {
        return !isUsed && !isExpired() && attemptCount < 5;
    }

    // Method to increment attempt count
    public void incrementAttemptCount() {
        this.attemptCount++;
    }
}