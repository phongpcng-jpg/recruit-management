package com.example.recruit_management.job.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.recruit_management.common.response.ApiResponse;
import com.example.recruit_management.job.constant.JobMessage;
import com.example.recruit_management.job.dto.JobCreateDTO;
import com.example.recruit_management.job.service.IJobService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobController {

    private final IJobService jobService;

    @PostMapping
    public ResponseEntity<ApiResponse<JobCreateDTO>> createJob(
        @Valid @RequestBody JobCreateDTO request
    ) {

        JobCreateDTO response = jobService.create(request);

        return ResponseEntity.ok(
                ApiResponse.success(
                    JobMessage.CREATE,
                    response
                )
        );

    }

}
