package com.quizforge;

import com.quizforge.model.AppUser;
import com.quizforge.model.Role;
import com.quizforge.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class QuizForgeApplication {
    public static void main(String[] args) { SpringApplication.run(QuizForgeApplication.class, args); }

    @Bean CommandLineRunner seedAdmin(UserRepository users, PasswordEncoder encoder,
            @Value("${app.admin.email:}") String email, @Value("${app.admin.password:}") String password) {
        return args -> {
            if (email != null && !email.isBlank() && password != null && password.length() >= 8
                    && users.findByEmail(email.toLowerCase()).isEmpty()) {
                AppUser admin = new AppUser(); admin.setName("QuizForge Admin");
                admin.setEmail(email.toLowerCase()); admin.setPassword(encoder.encode(password));
                admin.setRole(Role.ADMIN); users.save(admin);
            }
        };
    }
}
