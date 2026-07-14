package com.example.recruit_management.candidate.exception;

import lombok.Getter;


@Getter
public class EmailAlreadyExistsException extends RuntimeException {

    public EmailAlreadyExistsException(String message) {
        super(message);

    }
}
