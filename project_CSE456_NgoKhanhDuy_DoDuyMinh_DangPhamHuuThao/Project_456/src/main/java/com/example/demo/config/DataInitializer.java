package com.example.demo.config;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * DataInitializer: Tạo tài khoản mặc định khi khởi động ứng dụng lần đầu.
 *
 * Tài khoản mặc định:
 *   - Username: admin  | Password: admin123 | Role: ROLE_ADMIN
 *   - Username: user   | Password: user123  | Role: ROLE_USER
 */
@Configuration
@RequiredArgsConstructor
@Slf4j
public class DataInitializer {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    public CommandLineRunner initDefaultUsers() {
        return args -> {
            createUserIfNotExists("admin", "admin123", "ROLE_ADMIN");
            createUserIfNotExists("user",  "user123",  "ROLE_USER");
        };
    }

    private void createUserIfNotExists(String username, String rawPassword, String role) {
        if (userRepository.findByUsername(username).isEmpty()) {
            User u = User.builder()
                    .username(username)
                    .password(passwordEncoder.encode(rawPassword))
                    .role(role)
                    .build();
            userRepository.save(u);
            log.info("✅ Tạo tài khoản mặc định: {} ({})", username, role);
        }
    }
}
