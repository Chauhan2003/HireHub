package com.hirehub.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CandidateProfileResponse {

    private UUID profileId;

    private String headline;
    private String summary;
    private String phone;
    private String profileImageUrl;
    private Integer noticePeriodDays;

    private String country;
    private String state;
    private String city;
    private String postalCode;
    private String address;

    private String resumeUrl;
    private String linkedinUrl;
    private String githubUrl;
    private String portfolioUrl;
    private String websiteUrl;

    private String createdAt;
    private String updatedAt;
}