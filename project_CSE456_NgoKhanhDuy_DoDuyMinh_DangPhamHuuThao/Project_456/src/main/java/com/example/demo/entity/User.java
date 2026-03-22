package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * Entity lưu thông tin tài khoản đăng nhập.
 * Mỗi user có username, password (đã mã hoá BCrypt) và role.
 */
@Entity
@Table(name = "users")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Tên đăng nhập — duy nhất, không được null */
    @Column(nullable = false, unique = true, length = 50)
    private String username;

    /** Mật khẩu đã được mã hoá bằng BCrypt */
    @Column(nullable = false)
    private String password;

    /**
     * Vai trò: "ROLE_ADMIN" hoặc "ROLE_USER"
     * Spring Security yêu cầu tiền tố "ROLE_"
     */
    @Column(nullable = false, length = 20)
    private String role;
}
