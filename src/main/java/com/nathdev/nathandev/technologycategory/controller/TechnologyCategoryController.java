package com.nathdev.nathandev.technologycategory.controller;

import com.nathdev.nathandev.common.enums.Language;
import com.nathdev.nathandev.technologycategory.dto.TechnologyCategoryRequest;
import com.nathdev.nathandev.technologycategory.dto.TechnologyCategoryResponse;
import com.nathdev.nathandev.technologycategory.service.TechnologyCategoryService;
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
@RequestMapping("/api/technology-categories")
@RequiredArgsConstructor
@Tag(name = "Technology categories api")
public class TechnologyCategoryController {

    private final TechnologyCategoryService technologyCategoryService;

    @PostMapping
    @Operation(summary = "Create technology categories")
    public ResponseEntity<@NonNull TechnologyCategoryResponse> createTechnologyCategory(
            @Valid @RequestBody TechnologyCategoryRequest request,
            @RequestHeader(
                    value = HttpHeaders.ACCEPT_LANGUAGE,
                    defaultValue = "fr"
            ) String languageHeader
            ) {

        Language lang = Language.fromHeader(languageHeader);

        TechnologyCategoryResponse categoryResponse = technologyCategoryService.create(request, lang);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(categoryResponse);
    }
}
