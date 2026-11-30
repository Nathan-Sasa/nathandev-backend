package com.nathdev.nathandev.me.dto;

import com.nathdev.nathandev.common.enums.Available;

public record MeResponse(
        String name,
        String lastName,
        String fullName,
        String pseudo,
        String bio,
        Available status,
        String salutation,
        String avatar
) {
}
