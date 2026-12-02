
package com.hirehub.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CandidateProfileEducationResponse {

    private UUID profileId;
    private List<Education> educationList;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Education {

        private UUID id;
        private String institutionName;
        private String fieldOfStudy;
        private Integer startYear;
        private Integer endYear;
        private String score;
        private String description;

        private String createdAt;
        private String updatedAt;
    }
}