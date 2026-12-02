package com.hirehub.service;

import com.hirehub.constant.Constant;
import com.hirehub.dto.CandidateProfileEducationResponse;
import com.hirehub.dto.CandidateProfileExperienceResponse;
import com.hirehub.dto.CandidateProfileResponse;
import com.hirehub.dto.CreateCandidateEducationRequest;
import com.hirehub.dto.CreateCandidateExperienceRequest;
import com.hirehub.dto.GenericResponse;
import com.hirehub.entity.CandidateEducation;
import com.hirehub.entity.CandidateExperience;
import com.hirehub.entity.CandidateProfile;
import com.hirehub.repository.CandidateEducationRepository;
import com.hirehub.repository.CandidateExperienceRepository;
import com.hirehub.repository.CandidateProfileRepository;
import com.hirehub.security.AuthUser;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static com.hirehub.util.DateTimeUtil.formatDateToDDMMYYYY;
import static com.hirehub.util.DateTimeUtil.parseDateFromDDMMYYYY;

@Service
public class CandidateProfileService {

    private final CandidateProfileRepository candidateProfileRepository;
    private final CandidateExperienceRepository candidateExperienceRepository;
    private final CandidateEducationRepository candidateEducationRepository;

    public CandidateProfileService(CandidateProfileRepository candidateProfileRepository, CandidateExperienceRepository candidateExperienceRepository,
                                   CandidateEducationRepository candidateEducationRepository) {
        this.candidateProfileRepository = candidateProfileRepository;
        this.candidateExperienceRepository = candidateExperienceRepository;
        this.candidateEducationRepository = candidateEducationRepository;
    }

    public GenericResponse<CandidateProfileResponse> getProfile(AuthUser authUser) {

        CandidateProfile profile = candidateProfileRepository.findByUserId(authUser.getId()).orElse(null);
        if (profile == null) {
            return new GenericResponse<>(Constant.ERROR, "Candidate profile not found", null);
        }

        return new GenericResponse<>(Constant.SUCCESS, "Candidate profile fetched successfully", generateCandidateProfileResponse(profile));
    }

    private CandidateProfileResponse generateCandidateProfileResponse(CandidateProfile candidateProfile) {

        CandidateProfileResponse profileResponse = new CandidateProfileResponse();
        profileResponse.setProfileId(candidateProfile.getId());
        profileResponse.setHeadline(candidateProfile.getHeadline());
        profileResponse.setSummary(candidateProfile.getSummary());
        profileResponse.setPhone(candidateProfile.getPhone());
        profileResponse.setProfileImageUrl(candidateProfile.getProfileImageUrl());
        profileResponse.setNoticePeriodDays(candidateProfile.getNoticePeriodDays());
        profileResponse.setCountry(candidateProfile.getCountry());
        profileResponse.setState(candidateProfile.getState());
        profileResponse.setCity(candidateProfile.getCity());
        profileResponse.setPostalCode(candidateProfile.getPostalCode());
        profileResponse.setAddress(candidateProfile.getAddress());
        profileResponse.setResumeUrl(candidateProfile.getResumeUrl());
        profileResponse.setLinkedinUrl(candidateProfile.getLinkedinUrl());
        profileResponse.setGithubUrl(candidateProfile.getGithubUrl());
        profileResponse.setPortfolioUrl(candidateProfile.getPortfolioUrl());
        profileResponse.setWebsiteUrl(candidateProfile.getWebsiteUrl());
        profileResponse.setCreatedAt(formatDateToDDMMYYYY(candidateProfile.getCreatedAt()));
        profileResponse.setUpdatedAt(formatDateToDDMMYYYY(candidateProfile.getUpdatedAt()));

        return profileResponse;
    }

    public GenericResponse<CandidateProfileExperienceResponse> getProfileExperience(AuthUser authUser) {

        CandidateProfile profile = candidateProfileRepository.findByUserId(authUser.getId()).orElse(null);
        if (profile == null) {
            return new GenericResponse<>(Constant.ERROR, "Candidate profile not found", null);
        }

        List<CandidateExperience> experienceList = candidateExperienceRepository.findAllByCandidateProfileId(profile.getId());

        return new GenericResponse<>(Constant.SUCCESS, "Candidate profile experience fetched successfully",
                generateCandidateProfileExperienceResponse(profile, experienceList));
    }

    public GenericResponse<CandidateProfileExperienceResponse.Experience> createProfileExperience(AuthUser authUser,
                                                                                                 CreateCandidateExperienceRequest request) {

        CandidateProfile profile = candidateProfileRepository.findByUserId(authUser.getId()).orElse(null);
        if (profile == null) {
            return new GenericResponse<>(Constant.ERROR, "Candidate profile not found", null);
        }

        String dateValidationMessage = validateExperienceDates(request);
        if (dateValidationMessage != null) {
            return new GenericResponse<>(Constant.ERROR, dateValidationMessage, null);
        }

        var startDate = parseDateFromDDMMYYYY(request.getStartDate());
        var endDate = Boolean.TRUE.equals(request.getCurrentlyWorking())
                ? null
                : parseDateFromDDMMYYYY(request.getEndDate());

        CandidateExperience candidateExperience = new CandidateExperience();
        candidateExperience.setCandidateProfile(profile);
        candidateExperience.setCompanyName(request.getCompanyName());
        candidateExperience.setJobTitle(request.getJobTitle());
        candidateExperience.setEmploymentType(request.getEmploymentType());
        candidateExperience.setLocation(request.getLocation());
        candidateExperience.setCurrentlyWorking(request.getCurrentlyWorking());
        candidateExperience.setDescription(request.getDescription());
        candidateExperience.setStartDate(startDate);
        candidateExperience.setEndDate(endDate);

        candidateExperience = candidateExperienceRepository.save(candidateExperience);

        return new GenericResponse<>(Constant.SUCCESS, "Candidate experience created successfully", mapExperience(candidateExperience));
    }

    private CandidateProfileExperienceResponse generateCandidateProfileExperienceResponse(CandidateProfile profile, List<CandidateExperience> experienceList) {

        CandidateProfileExperienceResponse experienceResponse = new CandidateProfileExperienceResponse();
        experienceResponse.setProfileId(profile.getId());

        List<CandidateProfileExperienceResponse.Experience> experiences = new ArrayList<>();

        for (CandidateExperience candidateExperience : experienceList) {
            experiences.add(mapExperience(candidateExperience));
        }

        experienceResponse.setExperienceList(experiences);
        return experienceResponse;
    }

    public GenericResponse<CandidateProfileEducationResponse> getProfileEducation(AuthUser authUser) {

        CandidateProfile profile = candidateProfileRepository.findByUserId(authUser.getId()).orElse(null);
        if (profile == null) {
            return new GenericResponse<>(Constant.ERROR, "Candidate profile not found", null);
        }

        List<CandidateEducation> educationList = candidateEducationRepository.findAllByCandidateProfileId(profile.getId());

        return new GenericResponse<>(Constant.SUCCESS, "Candidate profile education fetched successfully",
                generateCandidateProfileEducationResponse(profile, educationList));
    }

    public GenericResponse<CandidateProfileEducationResponse.Education> createProfileEducation(AuthUser authUser,
                                                                                                 CreateCandidateEducationRequest request) {

        CandidateProfile profile = candidateProfileRepository.findByUserId(authUser.getId()).orElse(null);
        if (profile == null) {
            return new GenericResponse<>(Constant.ERROR, "Candidate profile not found", null);
        }

        CandidateEducation candidateEducation = new CandidateEducation();
        candidateEducation.setCandidateProfile(profile);
        candidateEducation.setInstitutionName(request.getInstitutionName());
        candidateEducation.setFieldOfStudy(request.getFieldOfStudy());
        candidateEducation.setStartYear(request.getStartYear());
        candidateEducation.setEndYear(request.getEndYear());
        candidateEducation.setScore(request.getScore());
        candidateEducation.setDescription(request.getDescription());

        candidateEducation = candidateEducationRepository.save(candidateEducation);

        return new GenericResponse<>(Constant.SUCCESS, "Candidate education created successfully", mapEducation(candidateEducation));
    }

    private CandidateProfileEducationResponse generateCandidateProfileEducationResponse(CandidateProfile profile, List<CandidateEducation> educationList) {

        CandidateProfileEducationResponse educationResponse = new CandidateProfileEducationResponse();
        educationResponse.setProfileId(profile.getId());

        List<CandidateProfileEducationResponse.Education> educations = new ArrayList<>();

        for (CandidateEducation candidateEducation : educationList) {
            educations.add(mapEducation(candidateEducation));
        }

        educationResponse.setEducationList(educations);
        return educationResponse;
    }

    private CandidateProfileExperienceResponse.Experience mapExperience(CandidateExperience candidateExperience) {
        CandidateProfileExperienceResponse.Experience experience = new CandidateProfileExperienceResponse.Experience();
        experience.setId(candidateExperience.getId());
        experience.setCompanyName(candidateExperience.getCompanyName());
        experience.setJobTitle(candidateExperience.getJobTitle());
        experience.setEmploymentType(candidateExperience.getEmploymentType());
        experience.setLocation(candidateExperience.getLocation());
        experience.setCurrentlyWorking(candidateExperience.getCurrentlyWorking());
        experience.setDescription(candidateExperience.getDescription());
        experience.setStartDate(formatDateToDDMMYYYY(candidateExperience.getStartDate()));
        experience.setEndDate(formatDateToDDMMYYYY(candidateExperience.getEndDate()));
        experience.setCreatedAt(formatDateToDDMMYYYY(candidateExperience.getCreatedAt()));
        experience.setUpdatedAt(formatDateToDDMMYYYY(candidateExperience.getUpdatedAt()));
        return experience;
    }

    private CandidateProfileEducationResponse.Education mapEducation(CandidateEducation candidateEducation) {
        CandidateProfileEducationResponse.Education education = new CandidateProfileEducationResponse.Education();
        education.setId(candidateEducation.getId());
        education.setInstitutionName(candidateEducation.getInstitutionName());
        education.setFieldOfStudy(candidateEducation.getFieldOfStudy());
        education.setStartYear(candidateEducation.getStartYear());
        education.setEndYear(candidateEducation.getEndYear());
        education.setScore(candidateEducation.getScore());
        education.setDescription(candidateEducation.getDescription());
        education.setCreatedAt(formatDateToDDMMYYYY(candidateEducation.getCreatedAt()));
        education.setUpdatedAt(formatDateToDDMMYYYY(candidateEducation.getUpdatedAt()));
        return education;
    }

    private String validateExperienceDates(CreateCandidateExperienceRequest request) {
        if (isInvalidDate(request.getStartDate())) {
            return "Invalid startDate format. Use dd/MM/yyyy";
        }
        if (!Boolean.TRUE.equals(request.getCurrentlyWorking()) && isInvalidDate(request.getEndDate())) {
            return "Invalid endDate format. Use dd/MM/yyyy";
        }
        return null;
    }

    private boolean isInvalidDate(String date) {
        return date != null && !date.isBlank() && parseDateFromDDMMYYYY(date) == null;
    }
}
