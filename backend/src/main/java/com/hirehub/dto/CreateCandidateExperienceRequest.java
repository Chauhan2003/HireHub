package com.hirehub.dto;

import com.hirehub.enums.EmploymentType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateCandidateExperienceRequest {

    private String companyName;
    private String jobTitle;
    private EmploymentType employmentType;
    private String location;
    private Boolean currentlyWorking;
    private String description;
    private String startDate;
    private String endDate;
}