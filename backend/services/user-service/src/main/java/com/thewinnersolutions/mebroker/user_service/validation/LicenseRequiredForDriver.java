package com.thewinnersolutions.mebroker.user_service.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = LicenseRequiredForDriverValidator.class)
@Documented
public @interface LicenseRequiredForDriver {
    String message() default "License number is required for driver role.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}