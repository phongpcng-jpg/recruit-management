package com.example.recruit_management.common.response;

import java.util.Collections;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class ApiResponse<T> {

    private Boolean success;

    private String message;

    private List<String> messages;

    private T data;

    public static <T> ApiResponse<T> success(T data) {
        return ApiResponse.<T>builder()
                .success(true)
                .message("Success")
                .messages(Collections.emptyList())
                .data(data)
                .build();
    }

    public static <T> ApiResponse<T> success(String message, T data) {
        return ApiResponse.<T>builder()
                .success(true)
                .message(message)
                .messages(Collections.emptyList())
                .data(data)
                .build();
    }

    public static <T> ApiResponse<T> success(List<String> messages, T data) {

        if (messages.size() == 0) {
            return success(data);
        }

        if (messages.size() == 1) {
            return success(messages.get(0), data);
        }


        return ApiResponse.<T>builder()
                .success(true)
                .message(null)
                .messages(messages)
                .data(data)
                .build();

    }

    public static <T> ApiResponse<T> fail(String message) {
        return ApiResponse.<T>builder()
                .success(false)
                .message(message)
                .messages(Collections.emptyList())
                .build();
    }

    public static <T> ApiResponse<T> fail(List<String> messages) {

        if (messages.size() == 0) {
            return fail("Fail");
        }

        if (messages.size() == 1) {
            return fail(messages.get(0));
        }

        return ApiResponse.<T>builder()
                .success(false)
                .message(null)
                .messages(messages)
                .build();
    }

}
