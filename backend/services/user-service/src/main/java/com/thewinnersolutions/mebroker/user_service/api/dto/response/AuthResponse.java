package com.thewinnersolutions.mebroker.user_service.api.dto.response;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// @Data is used to generate Getters, Setters, toString, equals, and hashCode
@Data
// @Builder is used to generate a build pattern to facilitate object creation.
@Builder
// @NoArgsConstructor is used to generate a construct without arguments
// (required by frameworks likeSpring)
@NoArgsConstructor
// @AllArgsConstructor is used to generate a construct with all arguments (for
// all fields)
@AllArgsConstructor
public class AuthResponse {

    // Token used to access protected resources (usually JWT)
    private String accessToken;

    // Token used to issue a new access token after the current one expires
    private String refreshToken;

    // Token type (usually "Bearer")
    private String tokenType = "Bearer";

    // Other details can be added if necessary, such as:
    private Long userId;
    private String username;
    private List<String> roles;
}