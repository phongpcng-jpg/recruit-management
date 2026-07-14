package com.example.recruit_management.candidate.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.recruit_management.candidate.dto.CandidateResponseDTO;
import com.example.recruit_management.candidate.entity.Candidate;


public interface CandidateRepository 
        extends JpaRepository<Candidate, Long> {

    boolean existsByEmail(String email);
    
    @Query("""
        SELECT new com.example.recruit_management.candidate.dto.CandidateResponseDTO(
            c.id,
            c.fullName,
            c.email,
            c.age,
            c.yearsOfExperience,
            c.address,
            c.bio,
            c.phoneNumber
        )
        From Candidate c
        WHERE (
            :keyword IS NULL
            OR :keyword = ''
            OR LOWER(c.fullName) LIKE LOWER(CONCAT('%', :keyword, '%'))
            OR LOWER(c.email) LIKE LOWER(CONCAT('%', :keyword, '%'))
        )
    """)
    Page<CandidateResponseDTO> findAllByKeyword(
        @Param("keyword") String keyword,
        Pageable pageable
    );

}
