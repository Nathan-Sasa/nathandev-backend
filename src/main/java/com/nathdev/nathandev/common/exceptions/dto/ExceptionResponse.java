package com.nathdev.nathandev.common.exceptions.dto;

import org.springframework.http.HttpStatus;

import java.time.Instant;

public record ExceptionResponse(
        Instant timestamp,
        int status,
        String code,
        String message,
        String path
) {
}
