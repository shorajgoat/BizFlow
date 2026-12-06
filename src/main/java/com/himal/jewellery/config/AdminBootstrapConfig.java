package com.himal.jewellery.config;

import com.himal.jewellery.user.User;
import com.himal.jewellery.user.UserRepository;
import com.himal.jewellery.user.UserService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AdminBootstrapConfig {

    @Bean
    public CommandLineRunner bootstrapAdmin(
            UserRepository userRepository,
            UserService userService,
            @Value("${app.bootstrap.admin.username:}") String username,
            @Value("${app.bootstrap.admin.password:}") String password,
            @Value("${app.bootstrap.admin.full-name:Administrator}") String fullName) {
        return args -> {
            if (username == null || username.isBlank()
                    || password == null || password.isBlank()
                    || userRepository.findByUsername(username).isPresent()) {
                return;
            }
            userService.registerUser(new User(fullName, username, password, "ADMIN"));
        };
    }
}
