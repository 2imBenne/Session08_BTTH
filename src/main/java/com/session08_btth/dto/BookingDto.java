package com.session08_btth.dto;

import com.session08_btth.validation.MedCode;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class BookingDto {

    // Bẫy 1: Để chặn tên rỗng hoặc toàn dấu cách, bắt buộc dùng @NotBlank
    @NotBlank(message = "Họ tên không được để trống và phải chứa ký tự hợp lệ")
    private String patientName;

    @NotNull(message = "Tuổi không được để trống")
    @Min(value = 0, message = "Tuổi phải lớn hơn hoặc bằng 0")
    private Integer age;

    @NotBlank(message = "Mã khoa khám không được để trống")
    @MedCode(message = "Mã khoa khám phải bắt đầu bằng 'MED_' (VD: MED_CARDIOLOGY)")
    private String departmentCode;

    // Constructors
    public BookingDto() {
    }

    // Getters and Setters
    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getDepartmentCode() {
        return departmentCode;
    }

    public void setDepartmentCode(String departmentCode) {
        this.departmentCode = departmentCode;
    }
}
