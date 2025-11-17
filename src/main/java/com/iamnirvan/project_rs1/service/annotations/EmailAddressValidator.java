package com.iamnirvan.project_rs1.service.annotations;

import com.iamnirvan.project_rs1.annotations.ValidateEmailAddressFormat;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class EmailAddressValidator implements ConstraintValidator<ValidateEmailAddressFormat, String> {

    @Override
    public boolean isValid(String email, ConstraintValidatorContext context) {
        if (email != null) {
            String emailPattern = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
            return email.matches(emailPattern);
        }
        return true;
    }
}
