package com.example.demo.converter;

import com.example.demo.entity.Department;
import com.example.demo.repository.DepartmentRepository;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

/**
 * CONVERTER: Tự động chuyển đổi ID (String từ HTML form <select>)
 * thành đối tượng Department khi Spring binding dữ liệu form vào Entity.
 *
 * Ví dụ: form gửi "3" (id) → Spring sẽ tự gọi Converter này
 *        để trả về Department có id=3 từ database.
 *
 * @Component → Spring tự đăng ký converter này vào ConversionService
 */
@Component
public class DepartmentConverter implements Converter<String, Department> {

    private final DepartmentRepository departmentRepository;

    public DepartmentConverter(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    @Override
    public Department convert(String source) {
        if (source == null || source.trim().isEmpty()) {
            return null; // Người dùng không chọn khoa → bỏ qua
        }
        try {
            Long id = Long.valueOf(source.trim());
            return departmentRepository.findById(id).orElse(null);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
