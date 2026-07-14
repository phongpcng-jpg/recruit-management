package com.example.recruit_management.candidate.dto;

import com.example.recruit_management.candidate.constant.CandidateMessage;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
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
public class CandidateCreateDTO {

    @NotBlank(message = CandidateMessage.FULL_NAME_NOT_BLANK)
    @Size(min = 5, max = 50, message = CandidateMessage.FULL_NAME_SIZE)
    private String fullName;

    @NotBlank(message = CandidateMessage.EMAIL_NOT_BLANK)
    @Email(message = CandidateMessage.EMAIL_CHECK)
    private String email;

    @NotNull(message = CandidateMessage.AGE_NOT_NULL)
    @Min(value = 18, message = CandidateMessage.AGE_MIN)
    private Integer age;

    @NotNull(message = CandidateMessage.YEAR_OF_EXPERIENCE_NOT_NULL)
    @Min(value = 0, message = CandidateMessage.YEAR_OF_EXPERIENCE_MIN)
    private Integer yearsOfExperience;

    @Pattern(regexp = "^0[35789]\\d{8}$", message = CandidateMessage.PHONE_PATTERN)
    @Builder.Default
    private String phoneNumber = null;

}
