package com.thewinnersolutions.mebroker.user_service.api.dto.response;

import lombok.Builder;
import lombok.Value;
import java.time.LocalDateTime;

/**
 * This is what is sent to the customer when they request user details or a user
 * list.
 * It must contain the minimum necessary and secure fields.
 */

// Makes the class immutable
@Value
// @Builder is used to generate a build pattern to facilitate object creation.
@Builder
public class UserResponse {

    private Integer userId;
    private Integer countryId;

    // Role details are simplified instead of sending the entire SystemRole Entity
    private String roleTitle;
    private String roleDescription;

    private String userName;
    private String email;
    private String phone;
    private String licenseNumber;
    private Integer attachmentFileId; // Profile picture file

    private Boolean isActive;
    private Boolean haveBroker;

    private LocalDateTime createdAt;
    private LocalDateTime lastOrderAt;

    // You can add simple IDs for users who created/updated
    private Integer createdById;
    private Integer updatedById;
}