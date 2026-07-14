package com.example.recruit_management.candidate.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.recruit_management.candidate.constant.CandidateMessage;
import com.example.recruit_management.candidate.dto.CandidateCreateDTO;
import com.example.recruit_management.candidate.dto.CandidateResponseDTO;
import com.example.recruit_management.candidate.dto.CandidateUpdateDTO;
import com.example.recruit_management.candidate.entity.Candidate;
import com.example.recruit_management.candidate.exception.EmailAlreadyExistsException;
import com.example.recruit_management.candidate.repository.CandidateRepository;
import com.example.recruit_management.candidate.service.ICandidateService;
import com.example.recruit_management.common.exception.ResourceNotFoundException;
import com.example.recruit_management.common.response.PageResponse;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class CandidateServiceImpl implements ICandidateService {

    private final CandidateRepository candidateRepository;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CandidateResponseDTO create(CandidateCreateDTO request) {
        
        if (candidateRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException(
                CandidateMessage.emailAlreadyExistsException(request.getEmail())
            );
        }

        Candidate candidateEntity = Candidate.builder()
                .id(null)
                .fullName(request.getFullName())
                .email(request.getEmail())
                .age(request.getAge())
                .yearsOfExperience(request.getYearsOfExperience())
                .phoneNumber(request.getPhoneNumber())
                .build();

        Candidate savedCandidate = candidateRepository.save(candidateEntity);

        return CandidateResponseDTO.builder()
                .id(savedCandidate.getId())
                .fullName(savedCandidate.getFullName())
                .email(savedCandidate.getEmail())
                .age(savedCandidate.getAge())
                .yearsOfExperience(savedCandidate.getYearsOfExperience())
                .phoneNumber(savedCandidate.getPhoneNumber())
                .build();

    }

    @Override
    public PageResponse<CandidateResponseDTO> getPagedCandidates(
        int page, 
        int size, 
        String sortBy, 
        String direction,
        String keyword
    ) {
        
        if (page < 0) {
            page = 0;
        }

        Sort sort = Sort.unsorted();

        if (sortBy != null && !sortBy.isBlank()
                && direction != null && !direction.isBlank()) {

            sort = direction.equalsIgnoreCase("DESC")
                    ? Sort.by(sortBy).descending()
                    : Sort.by(sortBy).ascending();

        }

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<CandidateResponseDTO> candidatePage = 
                candidateRepository.findAllByKeyword(keyword, pageable);

        return PageResponse.<CandidateResponseDTO>builder()
                .items(candidatePage.getContent())
                .page(candidatePage.getNumber())
                .size(candidatePage.getSize())
                .totalItems(candidatePage.getTotalElements())
                .totalPages(candidatePage.getTotalPages())
                .isLast(candidatePage.isLast())
                .build();
        
    }

    @Override
    public CandidateResponseDTO update(Long id, CandidateUpdateDTO request) {
        
        Candidate exist = candidateRepository.findById(id)
                .orElseThrow(
                    () -> new ResourceNotFoundException(
                        CandidateMessage.NOT_FOUND
                    )
                );

        exist.setAddress(request.getAddress());
        exist.setBio(request.getBio());

        Candidate savedCandidate = candidateRepository.save(exist);

        return CandidateResponseDTO.builder()
                .id(savedCandidate.getId())
                .fullName(savedCandidate.getFullName())
                .email(savedCandidate.getEmail())
                .age(savedCandidate.getAge())
                .yearsOfExperience(savedCandidate.getYearsOfExperience())
                .address(savedCandidate.getAddress())
                .bio(savedCandidate.getBio())
                .phoneNumber(savedCandidate.getPhoneNumber())
                .build();

    }

}
