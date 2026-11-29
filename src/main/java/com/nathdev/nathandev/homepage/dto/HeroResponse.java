package com.nathdev.nathandev.homepage.dto;

import com.nathdev.nathandev.media.dto.MediaResponse;
import com.nathdev.nathandev.technology.dto.TechnologyResponse;

import java.util.List;

public record HeroResponse(
        BioHomePageResponse bio,
        List<MediaResponse> media,
        List<TechnologyResponse> technologies
) {
}
