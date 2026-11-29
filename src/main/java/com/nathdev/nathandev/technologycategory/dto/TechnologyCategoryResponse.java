package com.nathdev.nathandev.technologycategory.dto;

public record TechnologyCategoryResponse(
        Long id,
        String name,
        String slug,
        String description
) {
}
