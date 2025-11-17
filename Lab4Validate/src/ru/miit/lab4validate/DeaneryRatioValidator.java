package ru.miit.lab4validate;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class DeaneryRatioValidator implements ConstraintValidator<ValidDeaneryRatio, Object> {

    @Override
    public void initialize(ValidDeaneryRatio constraintAnnotation) {
    }

    @Override
    public boolean isValid(Object value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }

        try {
            // Для класса Deanery
            if (value instanceof Deanery) {
                Deanery deanery = (Deanery) value;
                return isValidRatio(deanery.getTeachersCount(), deanery.getDepartmentsCount());
            }
            // Для класса PureDeanery
            else if (value instanceof PureDeanery) {
                PureDeanery pureDeanery = (PureDeanery) value;
                return isValidRatio(pureDeanery.getTeachersCount(), pureDeanery.getDepartmentsCount());
            }

            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private boolean isValidRatio(Integer teachersCount, Integer departmentsCount) {
        // Если какие-то значения null - пропускаем проверку (для них есть @NotNull)
        if (teachersCount == null || departmentsCount == null) {
            return true;
        }

        // Проверяем что departmentsCount > 0 (чтобы избежать деления на 0)
        if (departmentsCount <= 0) {
            return false;
        }

        // Проверяем соотношение: teachersCount / departmentsCount >= 3
        double ratio = (double) teachersCount / departmentsCount;
        return ratio >= 3.0;
    }
}