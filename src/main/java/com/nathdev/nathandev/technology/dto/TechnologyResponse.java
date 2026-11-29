package com.nathdev.nathandev.technology.dto;

import java.util.UUID;

public record TechnologyResponse(
        UUID uuid,
        String slug,
        String name,
        String icon
) {
}
