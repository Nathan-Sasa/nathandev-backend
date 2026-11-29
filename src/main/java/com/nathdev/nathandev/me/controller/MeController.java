package com.nathdev.nathandev.me.controller;

import com.nathdev.nathandev.common.enums.Language;
import com.nathdev.nathandev.me.dto.MeRequest;
import com.nathdev.nathandev.me.dto.MeResponse;
import com.nathdev.nathandev.me.entity.Me;
import com.nathdev.nathandev.me.service.MeService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/bio")
@RequiredArgsConstructor
@Tag(name = "Bio Api")
public class MeController {

    private final MeService meService;

    @PostMapping
    public ResponseEntity<@NonNull MeResponse> post(
            @Valid @RequestBody MeRequest request,
            Language acceptLanguage
    ) {

        MeResponse createdBio = meService.create(request, acceptLanguage);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdBio);
    }
}
