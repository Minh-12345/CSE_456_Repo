package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

/**
 * DEPARTMENT = Khoa / Ngành học
 * Quan hệ: 1 Khoa có nhiều Sinh viên (One-to-Many)
 */
@Entity
@Table(name = "departments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Mã khoa không được để trống")
    @Column(nullable = false, unique = true, length = 20)
    private String code; // VD: CNTT, QTKD, KTPM

    @NotBlank(message = "Tên khoa không được để trống")
    @Column(nullable = false)
    private String name; // VD: Công nghệ thông tin

    @Column(length = 500)
    private String description;
}
