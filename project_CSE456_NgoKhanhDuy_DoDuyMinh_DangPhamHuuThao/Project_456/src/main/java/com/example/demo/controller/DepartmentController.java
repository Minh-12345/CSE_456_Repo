package com.example.demo.controller;

import com.example.demo.entity.Department;
import com.example.demo.service.DepartmentService;
import com.example.demo.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * CONTROLLER: Xử lý toàn bộ các request liên quan đến Khoa (Department)
 */
@Controller
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService departmentService;
    private final StudentService studentService;

    public DepartmentController(DepartmentService departmentService, StudentService studentService) {
        this.departmentService = departmentService;
        this.studentService = studentService;
    }

    @GetMapping
    public String list(Model model) {
        var departments = departmentService.findAll();
        model.addAttribute("departments", departments);

        // Map<departmentId, soLuongSinhVien>
        Map<Long, Long> deptCounts = new LinkedHashMap<>();
        departments.forEach(d -> deptCounts.put(d.getId(), studentService.countByDepartmentId(d.getId())));
        model.addAttribute("deptCounts", deptCounts);

        return "departments/list";
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("department", new Department());
        model.addAttribute("pageTitle", "Thêm Khoa Mới");
        return "departments/form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("department", departmentService.findById(id));
        model.addAttribute("pageTitle", "Cập Nhật Khoa");
        return "departments/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("department") Department department,
                       BindingResult result,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("pageTitle", department.getId() == null ? "Thêm Khoa Mới" : "Cập Nhật Khoa");
            return "departments/form";
        }
        departmentService.save(department);
        redirectAttributes.addFlashAttribute("successMessage", "✅ Lưu khoa thành công!");
        return "redirect:/departments";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            Department dept = departmentService.findById(id);
            departmentService.deleteById(id);
            redirectAttributes.addFlashAttribute("successMessage",
                    "🗑️ Đã xoá khoa \"" + dept.getName() + "\"");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "❌ Không thể xoá khoa này vì còn sinh viên đang thuộc khoa!");
        }
        return "redirect:/departments";
    }
}
