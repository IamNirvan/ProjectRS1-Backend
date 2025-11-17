package com.iamnirvan.project_rs1.service.annotations;

import com.iamnirvan.project_rs1.annotations.ValidatePasswordFormat;
import jakarta.validation.ConstraintValidator;

public class PasswordStrengthValidator implements ConstraintValidator<ValidatePasswordFormat, String> {

    @Override
    public boolean isValid(String password, jakarta.validation.ConstraintValidatorContext context) {
        if (password != null) {
            String passwordPattern = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";
            return password.matches(passwordPattern);
        }
        return true;
    }
}
