package com.example.recruit_management.job.dto;

import com.example.recruit_management.job.constant.CompanyMessage;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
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
public class CompanyDTO {

    @NotBlank(message = CompanyMessage.NAME_NOT_BLANK)
    private String name;

    @Size(min = 10, max = 13, message = CompanyMessage.TAX_CODE_SIZE)
    private String taxCode;

}
