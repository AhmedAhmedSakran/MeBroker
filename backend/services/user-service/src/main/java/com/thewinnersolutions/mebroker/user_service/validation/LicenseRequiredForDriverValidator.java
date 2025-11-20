package com.thewinnersolutions.mebroker.user_service.validation;

import com.thewinnersolutions.mebroker.user_service.api.dto.request.UserCreateRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class LicenseRequiredForDriverValidator
        implements ConstraintValidator<LicenseRequiredForDriver, UserCreateRequest> {

    @Override
    public boolean isValid(UserCreateRequest request, ConstraintValidatorContext context) {
        if (request == null) {
            return true;
        }

        // If it's the driver, we check the license number
        if (request.getRoleName() != null && request.getRoleName().equalsIgnoreCase("Driver")) {
            boolean valid = request.getLicenseNumber() != null && !request.getLicenseNumber().isBlank();

            if (!valid) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate("License number is required for driver role.")
                        .addPropertyNode("licenseNumber")
                        .addConstraintViolation();
            }

            return valid;
        }

        // For other roles, it is not required.
        return true;
    }
}