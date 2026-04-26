package com.session08_btth.controller;

import com.session08_btth.dto.BookingDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/booking")
public class BookingController {

    @GetMapping
    public String showForm(Model model) {
        model.addAttribute("bookingDto", new BookingDto());
        return "booking-form";
    }

    // Bẫy 2: Cấu hình đúng vị trí BindingResult
    // Quan trọng: Đối tượng BindingResult phải đặt NGAY SAU đối tượng được gắn @Valid
    // Nếu chen Model vào giữa, Spring sẽ không bắt được lỗi và ném ra Exception 400.
    @PostMapping
    public String submitForm(
            @Valid @ModelAttribute("bookingDto") BookingDto bookingDto,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            return "booking-form"; // Nếu có lỗi, tải lại trang chứa form để hiển thị lỗi
        }

        // Xử lý thành công
        model.addAttribute("successMessage", "Đặt lịch khám thành công cho bệnh nhân " + bookingDto.getPatientName() + "!");
        return "booking-form"; // Ở đây trả về cùng một form nhưng kèm successMessage
    }
}
