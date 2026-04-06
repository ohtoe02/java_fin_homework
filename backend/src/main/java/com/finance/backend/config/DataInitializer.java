package com.finance.backend.config;

import com.finance.backend.model.Category;
import com.finance.backend.model.OperationType;
import com.finance.backend.model.Role;
import com.finance.backend.model.User;
import com.finance.backend.repository.CategoryRepository;
import com.finance.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Create Admin if not exists
        if (userRepository.findByUsername("admin").isEmpty()) {
            userRepository.save(User.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("admin"))
                    .role(Role.ADMIN)
                    .active(true)
                    .build());
        }

        // Add default categories if empty
        if (categoryRepository.count() == 0) {
            List<Category> defaults = List.of(
                Category.builder().name("Продукты").type(OperationType.EXPENSE).build(),
                Category.builder().name("Транспорт").type(OperationType.EXPENSE).build(),
                Category.builder().name("Жилье").type(OperationType.EXPENSE).build(),
                Category.builder().name("Развлечения").type(OperationType.EXPENSE).build(),
                Category.builder().name("Зарплата").type(OperationType.INCOME).build(),
                Category.builder().name("Прочее").type(OperationType.INCOME).build()
            );
            categoryRepository.saveAll(defaults);
        }
    }
}
