package com.nathdev.nathandev.technologycategory.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TechnologyCategoryRequest(
        @NotBlank(message = "French name is required")
        @Size(max = 80)
        String nameFr,

        @NotBlank(message = "English name is required")
        @Size(max = 80)
        String nameEn,

        @Size(max = 500)
        String descriptionFr,

        @Size(max = 500)
        String descriptionEn
) {
}
