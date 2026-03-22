package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * LoginController: Hiển thị trang đăng nhập.
 *
 * Lưu ý: POST /login được Spring Security tự xử lý,
 * không cần viết thêm method ở đây.
 */
@Controller
public class LoginController {

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }
}
