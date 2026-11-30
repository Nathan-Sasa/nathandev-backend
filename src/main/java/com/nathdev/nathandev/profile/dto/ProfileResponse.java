package com.nathdev.nathandev.profile.dto;

public record ProfileResponse(
        String slug,
        String title,
        Integer experience,
        String time

) {
}
