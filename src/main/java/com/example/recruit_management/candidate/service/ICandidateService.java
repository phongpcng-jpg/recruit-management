package com.example.recruit_management.candidate.service;

import com.example.recruit_management.candidate.dto.CandidateCreateDTO;
import com.example.recruit_management.candidate.dto.CandidateResponseDTO;
import com.example.recruit_management.candidate.dto.CandidateUpdateDTO;
import com.example.recruit_management.common.response.PageResponse;


public interface ICandidateService {

    CandidateResponseDTO create(CandidateCreateDTO request);

    PageResponse<CandidateResponseDTO> getPagedCandidates(
        int page,
        int size,
        String sortBy,
        String direction,
        String keyword
    );

    CandidateResponseDTO update(Long id, CandidateUpdateDTO request);

}
