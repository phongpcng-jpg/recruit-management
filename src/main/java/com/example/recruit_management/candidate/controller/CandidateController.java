package com.example.recruit_management.candidate.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.recruit_management.candidate.constant.CandidateMessage;
import com.example.recruit_management.candidate.dto.CandidateCreateDTO;
import com.example.recruit_management.candidate.dto.CandidateResponseDTO;
import com.example.recruit_management.candidate.service.ICandidateService;
import com.example.recruit_management.common.response.ApiResponse;
import com.example.recruit_management.common.response.PageResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/candidates")
@RequiredArgsConstructor
public class CandidateController {

    private final ICandidateService candidateService;

    @PostMapping
    public ResponseEntity<ApiResponse<CandidateResponseDTO>> createCandidate(
        @Valid @RequestBody CandidateCreateDTO request
    ) {

        CandidateResponseDTO response = candidateService.create(request);

        return ResponseEntity.ok(
                ApiResponse.success(
                    CandidateMessage.CREATED, 
                    response
                )
        );

    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<CandidateResponseDTO>>> getPagedCandidates(
        
        @RequestParam(name = "page", defaultValue = "0")
        int page,

        @RequestParam(name = "size", defaultValue = "10")
        int size,

        @RequestParam(name = "sortBy", required = false)
        String sortBy,

        @RequestParam(name = "direction", required = false)
        String direction,

        @RequestParam(name = "keyword", required = false)
        String keyword

    ) {

        PageResponse<CandidateResponseDTO> response =
                candidateService.getPagedCandidates(
                    page, 
                    size, 
                    sortBy, 
                    direction, 
                    keyword
                );

        return ResponseEntity.ok(
                ApiResponse.success(
                    CandidateMessage.GET_PAGE,
                    response
                )
        );

    }

}
