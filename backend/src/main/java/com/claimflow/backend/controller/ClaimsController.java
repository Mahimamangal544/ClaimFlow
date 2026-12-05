
package com.claimflow.backend.controller;

import com.claimflow.backend.entity.Claim;
import com.claimflow.backend.repository.ClaimRepository;
import com.claimflow.backend.entity.User;
import com.claimflow.backend.repository.UserRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/claims")
public class ClaimsController {

    private final ClaimRepository claimRepository;
    private final UserRepository userRepository;

    public ClaimsController(
            ClaimRepository claimRepository,
            UserRepository userRepository) {
        this.claimRepository = claimRepository;
        this.userRepository = userRepository;
    }

    @GetMapping
    public ResponseEntity<List<Claim>> getClaims(
            Authentication authentication) {

        User user = userRepository
                .findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Claim> claims = claimRepository
                .findByOrganisationId(user.getOrganisationId());

        return ResponseEntity.ok(claims);
    }
}
