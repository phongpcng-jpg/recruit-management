package com.example.recruit_management.job.service.impl;

import org.springframework.stereotype.Service;

import com.example.recruit_management.job.dto.CompanyDTO;
import com.example.recruit_management.job.dto.JobCreateDTO;
import com.example.recruit_management.job.entity.Job;
import com.example.recruit_management.job.repository.JobRepository;
import com.example.recruit_management.job.service.IJobService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class JobServiceImpl implements IJobService{

    private final JobRepository jobRepository;

    @Override
    public JobCreateDTO create(JobCreateDTO request) {

        Job jobEntity = Job.builder()
                .id(null)
                .title(request.getTitle())
                .companyName(request.getCompany().getName())
                .TaxCode(request.getCompany().getTaxCode())
                .build();

        Job savedJob = jobRepository.save(jobEntity);

        return JobCreateDTO.builder()
                .title(savedJob.getTitle())
                .company(
                    CompanyDTO.builder()
                            .name(savedJob.getCompanyName())
                            .taxCode(savedJob.getTaxCode())
                            .build()
                ).build();
        
    }

}
