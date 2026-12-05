
package com.claimflow.backend.service;

import com.claimflow.backend.entity.User;
import com.claimflow.backend.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User createUser(
            Long organisationId,
            Long branchId,
            String username,
            String rawPassword,
            String role) {

        if (userRepository
                .findByOrganisationIdAndUsername(
                        organisationId, username)
                .isPresent()) {
            throw new IllegalArgumentException(
                    "Username already exists in this organisation");
        }

        User user = new User();

        user.setOrganisationId(organisationId);
        user.setBranchId(branchId);
        user.setUsername(username);
        user.setPasswordHash(
                passwordEncoder.encode(rawPassword));
        user.setRole(role);
        user.setActive(true);
        user.setCreatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }
    
}
