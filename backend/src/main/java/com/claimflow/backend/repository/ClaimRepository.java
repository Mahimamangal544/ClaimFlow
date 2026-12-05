
package com.claimflow.backend.repository;

import com.claimflow.backend.entity.Claim;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ClaimRepository extends JpaRepository<Claim, Long> {

    List<Claim> findByOrganisationId(Long organisationId);

}
