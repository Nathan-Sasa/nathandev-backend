package com.nathdev.nathandev.profile.controller;

import com.nathdev.nathandev.common.enums.Language;
import com.nathdev.nathandev.profile.dto.ProfileRequest;
import com.nathdev.nathandev.profile.dto.ProfileResponse;
import com.nathdev.nathandev.profile.service.ProfileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profiles")
@RequiredArgsConstructor
@Tag(name= "Profile Api")
public class ProfileController {

    private final ProfileService profileService;

    @PostMapping
    public ResponseEntity<@NonNull ProfileResponse> createProfile(
            @Valid @RequestBody ProfileRequest profileRequest,
            @RequestHeader(
                    value = HttpHeaders.ACCEPT_LANGUAGE,
                    defaultValue = "fr"
            ) String headerLanguage
    ) {

        Language lang = Language.fromHeader(headerLanguage);

        ProfileResponse response = profileService.createProfile(profileRequest, lang);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/hero")
    @Operation(summary = "Get Profile on hero section")
    public ResponseEntity<@NonNull ProfileResponse> profileViewHero(
            @RequestHeader(
                    value = HttpHeaders.ACCEPT_LANGUAGE,
                    defaultValue = "fr"
            ) String headerLanguage
    ) {

        Language lang = Language.fromHeader(headerLanguage);

        ProfileResponse response = profileService.getProfileIsViewHero(lang);

        return ResponseEntity
                .ok(response);
    }
}
