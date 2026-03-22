package com.example.demo.repository;

import com.example.demo.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * REPOSITORY: Truy xuất database cho Student
 * Hỗ trợ tìm kiếm + phân trang (Pageable)
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Tìm kiếm theo tên hoặc MSSV, có phân trang
    @Query("SELECT s FROM Student s WHERE " +
           "(:keyword IS NULL OR :keyword = '' OR " +
           "LOWER(s.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(s.studentCode) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
           "AND (:status IS NULL OR :status = '' OR s.status = :status) " +
           "AND (:departmentId IS NULL OR s.department.id = :departmentId)")
    Page<Student> search(@Param("keyword") String keyword,
                         @Param("status") String status,
                         @Param("departmentId") Long departmentId,
                         Pageable pageable);

    // Đếm sinh viên theo trạng thái (cho dashboard)
    long countByStatus(String status);

    // Đếm sinh viên theo khoa (cho dashboard)
    long countByDepartmentId(Long departmentId);

    // Lấy 5 sinh viên mới nhất (cho dashboard)
    List<Student> findTop5ByOrderByIdDesc();
}
