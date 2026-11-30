package com.nathdev.nathandev.homepage.service;

import com.nathdev.nathandev.common.enums.Language;
import com.nathdev.nathandev.homepage.dto.BioHomePageResponse;
import com.nathdev.nathandev.homepage.dto.HeroResponse;
import com.nathdev.nathandev.me.dto.MeResponse;
import com.nathdev.nathandev.me.service.MeService;
import com.nathdev.nathandev.media.dto.MediaResponse;
import com.nathdev.nathandev.media.service.MediaService;
import com.nathdev.nathandev.profile.ProfileRepository;
import com.nathdev.nathandev.profile.dto.ProfileResponse;
import com.nathdev.nathandev.profile.service.ProfileService;
import com.nathdev.nathandev.technology.dto.TechnologyResponse;
import com.nathdev.nathandev.technology.service.TechnologyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HomePageService {

    private final TechnologyService technologyService;
    private final MeService meService;
    private final MediaService mediaService;
    private final ProfileService profileService;

    public HeroResponse getHeroResponse(Language language) {

        MeResponse me = meService.getMe(language);
        ProfileResponse profile = profileService.getProfileIsViewHero(language);
        List<MediaResponse> media = mediaService.getMedia();
        List<TechnologyResponse> technologies = technologyService
                .getTechnologiesByFeatureAndViewHero(true, true);

        return toHeroResponse(me, profile, media, technologies);
    }



    private HeroResponse toHeroResponse(
            MeResponse me,
            ProfileResponse profile,
            List<MediaResponse> media,
            List<TechnologyResponse> technologies
    ) {

        BioHomePageResponse bio = new BioHomePageResponse(
                me.name(),
                me.lastName(),
                me.fullName(),
                me.pseudo(),
                me.bio(),
                profile.title(),
                me.status(),
                me.salutation(),
                me.avatar()
        );

        return new HeroResponse(
                bio,
                media,
                technologies
        );
    }

}
