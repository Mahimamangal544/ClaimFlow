
package com.claimflow.backend.repository;

import com.claimflow.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByOrganisationIdAndUsername(
        Long organisationId,
        String username
    );

    Optional<User> findByUsername(String username);
}
