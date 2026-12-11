package com.salesanalyticsplatform.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CpfCnpjConstraintValidator
        implements ConstraintValidator<ValidCpfCnpj, String> {

    @Override
    public boolean isValid(String cpfCnpj, ConstraintValidatorContext context) {

        if (cpfCnpj == null || cpfCnpj.isBlank()) {
            return true;
        }

        if (cpfCnpj.length() == 11) {
            return CpfValidator.isValid(cpfCnpj);
        }

        if (cpfCnpj.length() == 14) {
            return CnpjValidator.isValid(cpfCnpj);
        }

        return false;
    }
}