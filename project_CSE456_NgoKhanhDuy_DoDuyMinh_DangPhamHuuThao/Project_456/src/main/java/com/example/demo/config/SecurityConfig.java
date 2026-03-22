package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * SecurityConfig: Cấu hình Spring Security cho toàn bộ ứng dụng.
 *
 * Luồng hoạt động:
 *  - Chưa đăng nhập → bị chuyển hướng về /login
 *  - Đăng nhập thành công → vào /dashboard
 *  - Đăng xuất → về /login?logout
 *
 * Spring Boot tự động kết nối UserDetailsServiceImpl + PasswordEncoder
 * thành DaoAuthenticationProvider (không cần khai báo thủ công).
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /** Mã hoá mật khẩu bằng BCrypt (strength mặc định = 10) */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Chuỗi bộ lọc bảo mật chính:
     *  - /login, tài nguyên tĩnh → public (không cần đăng nhập)
     *  - Tất cả URL còn lại     → phải đăng nhập
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/login", "/css/**", "/js/**", "/images/**", "/webjars/**").permitAll()
                .requestMatchers("/students/new", "/students/edit/**", "/students/save", "/students/delete/**").hasRole("ADMIN")
                .requestMatchers("/departments/new", "/departments/edit/**", "/departments/save", "/departments/delete/**").hasRole("ADMIN")
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")                   // Trang login tự làm
                .loginProcessingUrl("/login")          // Spring Security xử lý POST
                .defaultSuccessUrl("/dashboard", true) // Sau đăng nhập thành công
                .failureUrl("/login?error")            // Sai thông tin → báo lỗi
                .permitAll()
            )
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout")     // Sau đăng xuất
                .invalidateHttpSession(true)
                .clearAuthentication(true)
                .permitAll()
            );

        return http.build();
    }
}

