package com.hirehub.repository;

import com.hirehub.entity.CandidateExperience;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CandidateExperienceRepository extends JpaRepository<CandidateExperience, UUID> {

    @Query("SELECT e FROM CandidateExperience e WHERE e.candidateProfile.id = :candidateProfileId")
    List<CandidateExperience> findAllByCandidateProfileId(@Param("candidateProfileId") UUID candidateProfileId);
}