package com.pcbuild.config;

import com.pcbuild.entity.User;
import com.pcbuild.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostConstruct
    public void createDefaultUser() {

        // check if admin already exists
        if (userRepository.findByUsername("admin").isPresent()) {
            return;
        }

        User user = new User();
        user.setUsername("admin");
        user.setPassword(passwordEncoder.encode("admin123"));

        userRepository.save(user);

        System.out.println("✅ Default admin user created");
    }
}
