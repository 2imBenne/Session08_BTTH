package com.session08_btth.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MedCodeValidator implements ConstraintValidator<MedCode, String> {

    @Override
    public void initialize(MedCode constraintAnnotation) {
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        // Bẫy 3: Xử lý an toàn khi departmentCode là null (Không để nổ NullPointerException).
        // Nếu value là null, ta coi là không hợp lệ (trả về false).
        // @NotBlank sẽ bắt lỗi "để trống" riêng, lỗi này bổ trợ thêm.
        if (value == null) {
            return false; 
        }
        return value.startsWith("MED_");
    }
}
