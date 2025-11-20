package com.thewinnersolutions.mebroker.user_service.api.dto.request;

import lombok.Data;
import jakarta.validation.constraints.*;

/**
 * This is what the client sent when they attempt to log in.
 * It must contain only the fields necessary for authentication (such as
 * phone/email and password).
 */
@Data // @Data is used to generate Getters, Setters, toString, equals, and hashCode
public class LoginRequest {

    @NotBlank(message = "Phone or Email is required.")
    @Size(max = 100, message = "Phone or Email cannot exceed 100 characters.")
    private String PhoneOrEmail;

    @NotBlank(message = "Password is required.")
    @Size(min = 8, message = "Password must be at least 8 characters.")
    private String rawPassword;
}