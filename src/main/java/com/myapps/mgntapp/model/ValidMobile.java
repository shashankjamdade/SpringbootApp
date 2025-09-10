package com.myapps.mgntapp.model;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Documented
@Constraint(validatedBy = ValidMobileValidator.class)
@Target({ FIELD })
@Retention(RUNTIME)
public @interface ValidMobile {
    String message() default "Mobile number must be 10 digits or +91 followed by 10 digits.";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}

