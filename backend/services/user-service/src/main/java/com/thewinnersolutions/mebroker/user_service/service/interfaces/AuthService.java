package com.thewinnersolutions.mebroker.user_service.service.interfaces;

import com.thewinnersolutions.mebroker.user_service.api.dto.request.LoginRequest;
import com.thewinnersolutions.mebroker.user_service.api.dto.request.UserCreateRequest;
import com.thewinnersolutions.mebroker.user_service.api.dto.response.AuthResponse;

public interface AuthService {

    /**
     * Creates a new user account. @param request The registration details
     * (username, password, email).
     */
    void registerNewUser(UserCreateRequest request);

    /**
     * Authenticates user credentials and generates access/refresh tokens. @param
     * request The login credentials (username, password). @return AuthResponse
     * containing the tokens.
     */
    AuthResponse authenticateAndGenerateTokens(LoginRequest request);

    /**
     * Invalidates the current access token/session.@param token The token to be
     * invalidated.
     */
    void logout(String token);

    /**
     * Uses the refresh token to issue a new access token. @param refreshToken The
     * refresh token. @return AuthResponse containing the new tokens.
     */
    AuthResponse refreshAccessToken(String refreshToken);

    /**
     * Initiates the password reset process (e.g., sends a reset email). @param
     * email The user's email address.
     */
    void initiatePasswordReset(String email);

    /**
     * Completes the password reset process using a valid token. @param token The
     * password reset token. @param newPassword The new password chosen by the user.
     */
    void resetPassword(String token, String newPassword);

}