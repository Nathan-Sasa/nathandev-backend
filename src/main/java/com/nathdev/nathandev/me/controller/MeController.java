package com.nathdev.nathandev.me.controller;

import com.nathdev.nathandev.common.enums.Language;
import com.nathdev.nathandev.me.dto.MeRequest;
import com.nathdev.nathandev.me.dto.MeResponse;
import com.nathdev.nathandev.me.entity.Me;
import com.nathdev.nathandev.me.service.MeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bio")
@RequiredArgsConstructor
@Tag(name = "Bio Api")
public class MeController {

    private final MeService meService;

    @PostMapping
    public ResponseEntity<@NonNull MeResponse> post(
            @Valid @RequestBody MeRequest request,
            @RequestHeader(
                    value = HttpHeaders.ACCEPT_LANGUAGE,
                    defaultValue = "fr"
            ) String headerLanguage
    ) {

        Language language = Language.fromHeader(headerLanguage);

        MeResponse createdBio = meService.create(request, language);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdBio);
    }

    @GetMapping
    @Operation(summary = "Get Bio")
    public ResponseEntity<@NonNull MeResponse> getBio(
            @RequestHeader(
                    value = HttpHeaders.ACCEPT_LANGUAGE,
                    defaultValue = "fr"
            ) String headerLanguage
    ) {

        Language language = Language.fromHeader(headerLanguage);

        MeResponse response = meService.getMe(language);

        return  ResponseEntity
                .ok(response);

    }
}
