package com.myapps.mgntapp.model;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ValidMobileValidator implements ConstraintValidator<ValidMobile, String> {
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.trim().isEmpty()) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Mobile number is required.").addConstraintViolation();
            return false;
        }
        // Accept only 10 digits or +91 followed by exactly 10 digits
        if (value.matches("^\\d{10}$")) return true;
        if (value.matches("^\\+91\\d{10}$")) return true;
        // If it starts with +91 but not followed by 10 digits, set custom error message
        if (value.startsWith("+91") && !value.matches("^\\+91\\d{10}$")) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Mobile number after +91 must be exactly 10 digits.").addConstraintViolation();
        }
        // If it starts with digits but not exactly 10 digits, set custom error message
        else if (value.matches("^\\d+$") && !value.matches("^\\d{10}$")) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Mobile number must be exactly 10 digits or +91 followed by 10 digits.").addConstraintViolation();
        }
        // For all other cases, set generic error message
        else {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Mobile number must be 10 digits or +91 followed by 10 digits.").addConstraintViolation();
        }
        return false;
    }
}
