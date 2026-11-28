package com.nathdev.nathandev.project.dto;

import java.util.UUID;

public record ProjectResponse(
        UUID uuid,
        String slug,
        String name
) {
}
