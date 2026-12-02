package com.hirehub.controller;

import com.hirehub.dto.CreateCandidateEducationRequest;
import com.hirehub.dto.CreateCandidateExperienceRequest;
import com.hirehub.dto.GenericResponse;
import com.hirehub.security.AuthUser;
import com.hirehub.service.CandidateProfileService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/candidates/me/profile")
@PreAuthorize("hasRole('CANDIDATE')")
public class CandidateProfileController {

    private final CandidateProfileService candidateProfileService;

    public CandidateProfileController(CandidateProfileService candidateProfileService) {
        this.candidateProfileService = candidateProfileService;
    }

    @GetMapping()
    public ResponseEntity<GenericResponse<?>> getProfile(@AuthenticationPrincipal AuthUser authUser) {

        return ResponseEntity.ok(candidateProfileService.getProfile(authUser));
    }

    @GetMapping("/experience")
    public ResponseEntity<GenericResponse<?>> getProfileExperience(@AuthenticationPrincipal AuthUser authUser) {

        return ResponseEntity.ok(candidateProfileService.getProfileExperience(authUser));
    }

    @PostMapping("/experience")
    public ResponseEntity<GenericResponse<?>> createProfileExperience(@AuthenticationPrincipal AuthUser authUser,
                                                                      @RequestBody CreateCandidateExperienceRequest request) {

        return ResponseEntity.ok(candidateProfileService.createProfileExperience(authUser, request));
    }

    @GetMapping("/education")
    public ResponseEntity<GenericResponse<?>> getProfileEducation(@AuthenticationPrincipal AuthUser authUser) {

        return ResponseEntity.ok(candidateProfileService.getProfileEducation(authUser));
    }

    @PostMapping("/education")
    public ResponseEntity<GenericResponse<?>> createProfileEducation(@AuthenticationPrincipal AuthUser authUser,
                                                                     @RequestBody CreateCandidateEducationRequest request) {

        return ResponseEntity.ok(candidateProfileService.createProfileEducation(authUser, request));
    }
}