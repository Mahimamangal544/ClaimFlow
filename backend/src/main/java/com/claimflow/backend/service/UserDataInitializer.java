
package com.claimflow.backend.service;

import com.claimflow.backend.entity.User;
import com.claimflow.backend.repository.UserRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * UserDataInitializer
 */
@Component
public class UserDataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final UserService userService;

    @Value("${CLAIMFLOW_TEST_USER_PASSWORD:}")
    private String testPassword;

    public UserDataInitializer(
            UserRepository userRepository,
            UserService userService) {
        this.userRepository = userRepository;
        this.userService = userService;
    }

    @Override
    public void run(String... args) {

        if (testPassword == null || testPassword.isBlank()) {
            System.out.println("Test user creation skipped: password not configured.");
            return;
        }

        boolean exists = userRepository
                .findByOrganisationIdAndUsername(1L, "testuser")
                .isPresent();

        if (!exists) {
            User user = userService.createUser(
                    1L,
                    1L,
                    "testuser",
                    testPassword,
                    "ADMINISTRATOR"
            );

            System.out.println(
                    "Test user created successfully: " + user.getUsername());
        } else {
    System.out.println("Test user already exists.");
}
    }
}
