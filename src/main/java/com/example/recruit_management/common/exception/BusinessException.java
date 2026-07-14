package com.example.recruit_management.common.exception;

import lombok.Getter;


@Getter
public class BusinessException extends RuntimeException {

    public BusinessException(String message) {
        super(message);
    }

}