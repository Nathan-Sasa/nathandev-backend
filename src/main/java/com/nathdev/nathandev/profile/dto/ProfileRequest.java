package com.nathdev.nathandev.profile.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ProfileRequest(
        @NotBlank(message = "French title is required")
        @Size(max = 80)
        String titleFr,

        @NotBlank(message = "English title is required")
        @Size(max = 80)
        String titleEn,

        Integer experience,

        @NotBlank(message = "time in french is required")
        @Size(max = 15)
        String timeFr,

        @NotBlank(message = "time in english is required")
        String timeEn,

        boolean feature,
        boolean viewHero
) {
}
