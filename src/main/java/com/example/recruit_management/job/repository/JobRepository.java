package com.example.recruit_management.job.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.recruit_management.job.entity.Job;


public interface JobRepository 
        extends JpaRepository<Job, Long>{

}
