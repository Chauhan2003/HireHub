package com.hirehub.repository;

import com.hirehub.entity.CandidateProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CandidateProfileRepository extends JpaRepository<CandidateProfile, UUID> {

    @Query("SELECT cp FROM CandidateProfile cp WHERE cp.user.id = :userId")
    Optional<CandidateProfile> findByUserId(@Param("userId") UUID userId);
}
