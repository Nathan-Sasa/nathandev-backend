package com.nathdev.nathandev.homepage.controller;

import com.nathdev.nathandev.common.enums.Language;
import com.nathdev.nathandev.homepage.dto.HeroResponse;
import com.nathdev.nathandev.homepage.service.HomePageService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/home-page")
@RequiredArgsConstructor
@Tag(name = "home Page Api")
@CrossOrigin(
        origins = {
                "http://localhost:4200",
                "http://localhost:4000"
        }
)
public class HomePageController {

    private final HomePageService homePageService;

    @GetMapping("/hero")
    public ResponseEntity<@NonNull HeroResponse> getHeroResponse(
            @RequestHeader(
                    value = HttpHeaders.ACCEPT_LANGUAGE,
                    defaultValue = "fr"
            ) String headerLanguage
    ){

        Language language = Language.fromHeader(headerLanguage);

        HeroResponse heroResponse = homePageService.getHeroResponse(language);

        return ResponseEntity
                .ok(heroResponse);
    }
}
