package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * ENTITY Student - đại diện cho bảng "students" trong database
 * Quan hệ: nhiều Sinh viên thuộc 1 Khoa (ManyToOne với Department)
 */
@Entity
@Table(name = "students")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ──── THÔNG TIN CƠ BẢN ────

    @NotBlank(message = "MSSV không được để trống")
    @Column(unique = true, nullable = false, length = 20)
    private String studentCode; // Mã số sinh viên, VD: SV2024001

    @NotBlank(message = "Họ tên không được để trống")
    @Size(min = 2, max = 100, message = "Họ tên từ 2–100 ký tự")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không hợp lệ")
    @Column(unique = true, nullable = false)
    private String email;

    @Pattern(regexp = "^(0[3|5|7|8|9])[0-9]{8}$", message = "SĐT không hợp lệ (VD: 0912345678)")
    private String phone;

    // ──── THÔNG TIN CÁ NHÂN ────

    private String gender; // Nam / Nữ / Khác

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    private String address; // Địa chỉ thường trú

    // ──── THÔNG TIN HỌC TẬP ────

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department; // Thuộc khoa nào

    @Column(name = "enrollment_year")
    private Integer enrollmentYear; // Năm nhập học, VD: 2022

    @DecimalMin(value = "0.0", message = "GPA không được âm")
    @DecimalMax(value = "10.0", message = "GPA tối đa 10.0")
    @Column(name = "gpa")
    private Double gpa; // Điểm trung bình tích lũy (thang 10)

    private String status; // Đang học / Tốt nghiệp / Bảo lưu / Đình chỉ
}
