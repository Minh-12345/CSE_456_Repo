package com.example.demo.service;

import com.example.demo.entity.Student;
import org.springframework.data.domain.Page;

import java.util.List;

/**
 * SERVICE INTERFACE: Định nghĩa các hành động cho Sinh viên
 */
public interface StudentService {

    // Tìm kiếm có lọc + phân trang
    Page<Student> search(String keyword, String status, Long departmentId, int page, int size);

    Student findById(Long id);

    void save(Student student);

    void deleteById(Long id);

    // Thống kê cho Dashboard
    long countAll();
    long countByStatus(String status);
    long countByDepartmentId(Long departmentId);
    List<Student> findTop5Recent();
}
