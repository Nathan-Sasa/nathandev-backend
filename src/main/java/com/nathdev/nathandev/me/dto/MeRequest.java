package com.nathdev.nathandev.me.dto;

import com.nathdev.nathandev.common.enums.Available;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MeRequest(
        @NotBlank(message = "Name is required")
        @Size(max = 50)
        String name,

        @NotBlank(message = "LastName is required")
        @Size(max = 50)
        String lastName,

        @NotBlank(message = "FullName is required")
        @Size(max = 50)
        String fullName,

        @NotBlank(message = "Pseudo is required")
        @Size(max = 50)
        String pseudo,

        @NotBlank(message = "French bio is required")
        @Size(max = 250)
        String bioFr,

        @NotBlank(message = "English is required")
        @Size(max = 250)
        String bioEn,

        @NotBlank(message = "Status is required")
        Available status,

        @NotBlank(message = "Frenche salutation is required")
        @Size(max = 30)
        String salutationFr,

        @NotBlank(message = "English salutation is required")
        @Size(max = 30)
        String salutationEn
) {
}
