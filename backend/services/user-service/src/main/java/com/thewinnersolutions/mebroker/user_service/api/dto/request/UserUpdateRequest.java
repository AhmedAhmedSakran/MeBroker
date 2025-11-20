package com.thewinnersolutions.mebroker.user_service.api.dto.request;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Optional;

/**
 * This is used to edit specific fields. All fields are optional,
 * because the user may submit only one field for editing.
 * We use Optional to avoid updating fields with null if the client doesn't send
 * them
 */
@Data // @Data is used to generate Getters, Setters, toString, equals, and hashCode
public class UserUpdateRequest {

    private Optional<Integer> countryId;
    private Optional<String> userName;

    @Email(message = "Email must be valid.")
    private Optional<String> email;

    private Optional<String> phone;
    private Optional<String> licenseNumber;
    private Optional<Integer> attachmentFileId;
    private Optional<Boolean> isActive;
    private Optional<Boolean> haveBroker;

    // Password updating is usually done in a separate endpoint
    private Optional<String> newPassword;

    // Updating the role may require administrative privileges.
    private Optional<Integer> roleId;
}
