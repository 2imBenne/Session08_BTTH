package com.session08_btth.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = MedCodeValidator.class)
@Target({ElementType.FIELD, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface MedCode {
    String message() default "Mã khoa khám không hợp lệ (phải bắt đầu bằng MED_)";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
