package ru.miit.lab4validate;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = DeaneryRatioValidator.class)
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidDeaneryRatio {
    String message() default "Количество преподавателей на кафедру должно быть не менее 3";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}