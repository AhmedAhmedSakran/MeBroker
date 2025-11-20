package com.thewinnersolutions.mebroker.user_service.domain.repository;

import com.thewinnersolutions.mebroker.user_service.domain.entity.UserToken;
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
public interface UserTokenRepository extends JpaRepository<UserToken, Integer> {

    // Search by tokens for a specific user
    List<UserToken> findByUserUserId(Long userId);

    // Search for active tokens for a specific user
    List<UserToken> findByUserUserIdAndIsRevokedFalse(Long userId);

    // Search with a specific token
    Optional<UserToken> findByTokenValue(String tokenValue);

    // Search with expired tokens
    List<UserToken> findByExpiresAtBefore(LocalDateTime dateTime);

    // Search with tokens is invalid
    List<UserToken> findByIsRevokedTrue();

    // Check if token is active
    boolean existsByTokenValueAndIsRevokedFalseAndExpiresAtAfter(String tokenValue, LocalDateTime dateTime);

    // Cancel all tokens for a user
    @Modifying
    @Transactional
    @Query("UPDATE UserToken t SET t.isRevoked = true WHERE t.user.userId = :userId")
    int revokeAllUserTokens(@Param("userId") Long userId);

    // Cancel a specified token
    @Modifying
    @Transactional
    @Query("UPDATE UserToken t SET t.isRevoked = true WHERE t.tokenValue = :tokenValue")
    int revokeToken(@Param("tokenValue") String tokenValue);

    // Delete expired tokens
    @Modifying
    @Transactional
    @Query("DELETE FROM UserToken t WHERE t.expiresAt < :currentTime")
    int deleteExpiredTokens(@Param("currentTime") LocalDateTime currentTime);

    // Search for the latest active token for a user
    @Query("SELECT t FROM UserToken t WHERE t.user.userId = :userId AND t.isRevoked = false AND t.expiresAt > :currentTime ORDER BY t.createdAt DESC")
    List<UserToken> findLatestActiveTokenByUser(@Param("userId") Long userId,
            @Param("currentTime") LocalDateTime currentTime);
}