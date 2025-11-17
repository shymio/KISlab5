package ru.miit.lab4validate;

import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import javax.validation.Validator;
import javax.validation.ValidatorFactory;
import java.util.Set;

public class Lab4Start {

    public static void main(String args[]) {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Validator validator = factory.getValidator();

        try {
            // Тест 1: Корректное соотношение (15 преподавателей / 3 кафедры = 5)
            System.out.println("=== ТЕСТ 1: КОРРЕКТНОЕ СООТНОШЕНИЕ ===");
            Deanery deanery1 = new Deanery();
            deanery1.setName("Деканат ФИТ");
            deanery1.setCode("D001");
            deanery1.setFaculty("ФИТ");
            deanery1.setDepartmentsCount(3);
            deanery1.setTeachersCount(15); // 15/3 = 5 >= 3 ✓

            Set<ConstraintViolation<Deanery>> violations1 = validator.validate(deanery1);
            printViolations("Deanery (корректное соотношение)", violations1);

            // Тест 2: Некорректное соотношение (5 преподавателей / 3 кафедры = 1.67)
            System.out.println("\n=== ТЕСТ 2: НЕКОРРЕКТНОЕ СООТНОШЕНИЕ ===");
            Deanery deanery2 = new Deanery();
            deanery2.setName("Деканат Экономики");
            deanery2.setCode("R001");
            deanery2.setFaculty("ЭФ");
            deanery2.setDepartmentsCount(3);
            deanery2.setTeachersCount(5); // 5/3 = 1.67 < 3 ✗

            Set<ConstraintViolation<Deanery>> violations2 = validator.validate(deanery2);
            printViolations("Deanery (некорректное соотношение)", violations2);

            // Тест 3: PureDeanery с XML конфигурацией
            System.out.println("\n=== ТЕСТ 3: PURE DEANERY (XML) ===");
            PureDeanery pureDeanery = new PureDeanery();
            pureDeanery.setName("Деканат Лингвистики");
            pureDeanery.setCode("R003");
            pureDeanery.setFaculty("Филфак");
            pureDeanery.setDepartmentsCount(4);
            pureDeanery.setTeachersCount(8); // 8/4 = 2 < 3 ✗

            Set<ConstraintViolation<PureDeanery>> violations3 = validator.validate(pureDeanery);
            printViolations("PureDeanery", violations3);

        } finally {
            factory.close();
        }
    }

    private static <T> void printViolations(String className, Set<ConstraintViolation<T>> violations) {
        if (violations.isEmpty()) {
            System.out.println(className + ": Нарушений не найдено! ✓");
        } else {
            System.out.println(className + ": Найдены нарушения:");
            for (ConstraintViolation<T> viol : violations) {
                System.out.println("  - " + viol.getPropertyPath() + ": " + viol.getMessage());
            }
        }
    }
}