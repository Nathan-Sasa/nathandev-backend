package com.nathdev.nathandev.homepage.dto;

import com.nathdev.nathandev.common.enums.Available;

public record BioHomePageResponse(
        String name,
        String lastName,
        String fullName,
        String pseudo,
        String bio,
        String title,
        Available status,
        String salutation,
        String avatar
) {
}
