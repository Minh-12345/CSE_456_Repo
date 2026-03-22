package com.example.demo.service;

import com.example.demo.entity.Department;

import java.util.List;

/**
 * SERVICE INTERFACE: Định nghĩa các hành động cho Khoa (Department)
 */
public interface DepartmentService {

    List<Department> findAll();

    Department findById(Long id);

    void save(Department department);

    void deleteById(Long id);

    boolean existsByCode(String code);
}
