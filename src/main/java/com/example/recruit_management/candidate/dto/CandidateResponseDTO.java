package com.example.recruit_management.candidate.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CandidateResponseDTO {
    
    private Long id;
    
    private String fullName;
    
    private String email;
    
    private Integer age;
    
    private Integer yearsOfExperience;

    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private String address;

    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private String bio;

    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private String phoneNumber;

}
