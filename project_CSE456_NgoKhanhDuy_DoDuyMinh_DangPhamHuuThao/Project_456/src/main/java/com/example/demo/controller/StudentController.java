package com.example.demo.controller;

import com.example.demo.entity.Student;
import com.example.demo.service.DepartmentService;
import com.example.demo.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * CONTROLLER: Xử lý toàn bộ các request liên quan đến Sinh viên
 *
 * @Controller      → MVC, trả về tên file HTML (không phải JSON)
 * @RequestMapping  → tất cả URL trong class bắt đầu bằng /students
 */
@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;
    private final DepartmentService departmentService;

    public StudentController(StudentService studentService, DepartmentService departmentService) {
        this.studentService = studentService;
        this.departmentService = departmentService;
    }

    // ─── DANH SÁCH + TÌM KIẾM + PHÂN TRANG ───

    @GetMapping
    public String list(@RequestParam(required = false) String keyword,
                       @RequestParam(required = false) String status,
                       @RequestParam(required = false) Long departmentId,
                       @RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "8") int size,
                       Model model) {

        Page<Student> studentPage = studentService.search(keyword, status, departmentId, page, size);

        model.addAttribute("studentPage", studentPage);
        model.addAttribute("keyword", keyword);
        model.addAttribute("filterStatus", status);
        model.addAttribute("filterDeptId", departmentId);
        model.addAttribute("departments", departmentService.findAll());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", studentPage.getTotalPages());
        return "students/list";
    }

    // ─── XEM CHI TIẾT ───

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("student", studentService.findById(id));
        return "students/detail";
    }

    // ─── HIỂN THỊ FORM THÊM MỚI ───

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("departments", departmentService.findAll());
        model.addAttribute("pageTitle", "Thêm Sinh Viên Mới");
        return "students/form";
    }

    // ─── HIỂN THỊ FORM SỬA ───

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("student", studentService.findById(id));
        model.addAttribute("departments", departmentService.findAll());
        model.addAttribute("pageTitle", "Cập Nhật Sinh Viên");
        return "students/form";
    }

    // ─── LƯU (THÊM MỚI / CẬP NHẬT) ───

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("student") Student student,
                       BindingResult result,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("departments", departmentService.findAll());
            model.addAttribute("pageTitle", student.getId() == null ? "Thêm Sinh Viên Mới" : "Cập Nhật Sinh Viên");
            return "students/form";
        }
        boolean isNew = (student.getId() == null);
        studentService.save(student);
        redirectAttributes.addFlashAttribute("successMessage",
                isNew ? "✅ Thêm sinh viên \"" + student.getName() + "\" thành công!"
                      : "✅ Cập nhật sinh viên \"" + student.getName() + "\" thành công!");
        return "redirect:/students";
    }

    // ─── XOÁ ───

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Student student = studentService.findById(id);
        studentService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage",
                "🗑️ Đã xoá sinh viên \"" + student.getName() + "\"");
        return "redirect:/students";
    }
}
