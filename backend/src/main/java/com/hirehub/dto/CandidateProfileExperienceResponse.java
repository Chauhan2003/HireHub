
package com.hirehub.dto;

import com.hirehub.enums.EmploymentType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CandidateProfileExperienceResponse {

    private UUID profileId;
    private List<Experience> experienceList;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Experience {

        private UUID id;
        private String companyName;
        private String jobTitle;
        private EmploymentType employmentType;
        private String location;
        private Boolean currentlyWorking;
        private String description;
        private String startDate;
        private String endDate;

        private String createdAt;
        private String updatedAt;
    }
}
