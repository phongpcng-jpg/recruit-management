package com.example.recruit_management.job.dto;

import com.example.recruit_management.job.constant.JobMessage;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class JobCreateDTO {

    @NotBlank(message = JobMessage.TITLE_NOT_BLANK)
    private String title;

    @NotNull(message = JobMessage.COMPANY_NOT_NULL)
    @Valid
    private CompanyDTO company;

    // Additional field here

}
