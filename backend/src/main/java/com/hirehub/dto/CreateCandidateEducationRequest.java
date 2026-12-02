package com.hirehub.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateCandidateEducationRequest {

    private String institutionName;
    private String fieldOfStudy;
    private Integer startYear;
    private Integer endYear;
    private String score;
    private String description;
}