package com.example.demo.controller;

import com.example.demo.service.DepartmentService;
import com.example.demo.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * CONTROLLER: Dashboard - trang tổng quan thống kê
 */
@Controller
@RequestMapping("/dashboard")
public class DashboardController {

    private final StudentService studentService;
    private final DepartmentService departmentService;

    public DashboardController(StudentService studentService, DepartmentService departmentService) {
        this.studentService = studentService;
        this.departmentService = departmentService;
    }

    @GetMapping
    public String dashboard(Model model) {
        // ── Số liệu thống kê ──
        model.addAttribute("totalStudents",  studentService.countAll());
        model.addAttribute("countActive",    studentService.countByStatus("Đang học"));
        model.addAttribute("countGraduated", studentService.countByStatus("Tốt nghiệp"));
        model.addAttribute("countSuspended", studentService.countByStatus("Đình chỉ"));

        // ── Danh sách khoa + số lượng sinh viên mỗi khoa (dùng Map) ──
        var departments = departmentService.findAll();
        model.addAttribute("departments", departments);
        model.addAttribute("totalDepts", departments.size());

        // Map<departmentId, soLuongSinhVien>
        Map<Long, Long> deptCounts = new LinkedHashMap<>();
        departments.forEach(d -> deptCounts.put(d.getId(), studentService.countByDepartmentId(d.getId())));
        model.addAttribute("deptCounts", deptCounts);

        // ── 5 sinh viên mới nhất ──
        model.addAttribute("recentStudents", studentService.findTop5Recent());

        return "dashboard/index";
    }
}
