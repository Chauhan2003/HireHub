package com.hirehub.repository;

import com.hirehub.entity.CandidateEducation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CandidateEducationRepository extends JpaRepository<CandidateEducation, UUID> {

    @Query("SELECT e FROM CandidateEducation e WHERE e.candidateProfile.id = :candidateProfileId")
    List<CandidateEducation> findAllByCandidateProfileId(@Param("candidateProfileId") UUID candidateProfileId);
}