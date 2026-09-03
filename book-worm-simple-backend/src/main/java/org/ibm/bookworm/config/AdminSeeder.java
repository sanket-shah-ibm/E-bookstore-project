package org.ibm.bookworm.config;

import org.ibm.bookworm.entity.User;
import org.ibm.bookworm.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminSeeder implements ApplicationRunner {
    private final UserRepository users;
    private final PasswordEncoder passwords;
    private final String name;
    private final String email;
    private final String password;

    public AdminSeeder(
            UserRepository users,
            PasswordEncoder passwords,
            @Value("${app.admin.name}") String name,
            @Value("${app.admin.email}") String email,
            @Value("${app.admin.password}") String password) {
        this.users = users;
        this.passwords = passwords;
        this.name = name;
        this.email = email.toLowerCase();
        this.password = password;
    }

    @Override
    public void run(ApplicationArguments args) {
        User admin = users.findByEmailIgnoreCase(email).orElseGet(User::new);
        admin.setName(name);
        admin.setEmail(email);
        admin.setPasswordHash(passwords.encode(password));
        admin.setRole("ADMIN");
        users.save(admin);
    }
}
