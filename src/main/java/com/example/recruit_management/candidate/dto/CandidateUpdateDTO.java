package com.example.recruit_management.candidate.dto;

import com.example.recruit_management.candidate.constant.CandidateMessage;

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
public class CandidateUpdateDTO {

    @NotBlank(message = CandidateMessage.ADDRESS_NOT_BLANK)
    private String address;

    @Size(min = 10, max = 200, message = CandidateMessage.BIO_SIZE)
    private String bio;

}
