package com.example.demo.service.impl;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.StudentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * SERVICE IMPL: Cài đặt cụ thể logic nghiệp vụ cho Sinh viên
 */
@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Page<Student> search(String keyword, String status, Long departmentId, int page, int size) {
        // Sắp xếp theo id giảm dần (mới nhất hiển thị đầu tiên)
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        String kw = (keyword != null && !keyword.trim().isEmpty()) ? keyword.trim() : null;
        String st = (status != null && !status.trim().isEmpty()) ? status.trim() : null;
        return studentRepository.search(kw, st, departmentId, pageable);
    }

    @Override
    public Student findById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sinh viên id=" + id));
    }

    @Override
    public void save(Student student) {
        studentRepository.save(student);
    }

    @Override
    public void deleteById(Long id) {
        studentRepository.deleteById(id);
    }

    @Override
    public long countAll() {
        return studentRepository.count();
    }

    @Override
    public long countByStatus(String status) {
        return studentRepository.countByStatus(status);
    }

    @Override
    public long countByDepartmentId(Long departmentId) {
        return studentRepository.countByDepartmentId(departmentId);
    }

    @Override
    public List<Student> findTop5Recent() {
        return studentRepository.findTop5ByOrderByIdDesc();
    }
}
