package com.example.recruit_management.job.service;

import com.example.recruit_management.job.dto.JobCreateDTO;


public interface IJobService {

    JobCreateDTO create(JobCreateDTO request);

}
