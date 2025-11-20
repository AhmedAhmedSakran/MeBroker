package com.thewinnersolutions.mebroker.user_service.api.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.thewinnersolutions.mebroker.user_service.validation.LicenseRequiredForDriver;
import jakarta.validation.constraints.*;

// This is what is received from the client when creating a new user
@NoArgsConstructor
@AllArgsConstructor
@Data // @Data is used to generate Getters, Setters, toString, equals, and hashCode
@LicenseRequiredForDriver
public class UserCreateRequest {

    @NotNull(message = "Country ID is required.")
    private Integer countryId;

    @NotBlank(message = "Role Title is required.")
    @Size(max = 50)
    private String roleTitle;

    @NotBlank(message = "Username is required.")
    @Size(max = 100)
    private String userName;

    @NotBlank(message = "Email is required.")
    @Email(message = "Email must be valid.")
    @Size(max = 100)
    private String email;

    @NotBlank(message = "Password is required.")
    @Size(min = 8, message = "Password must be at least 8 characters.")
    private String rawPassword; // We use rawPassword here before hashing it

    @NotBlank(message = "Phone number is required.")
    private String phone;

    /**
     * License number is required only if the user's role is associated with the
     * Breakdown Service.
     * For all other roles, this field should be null or ignored.
     */
    private String licenseNumber;

    @NotNull(message = "Attachment File ID is required.")
    private Integer attachmentFileId;
}