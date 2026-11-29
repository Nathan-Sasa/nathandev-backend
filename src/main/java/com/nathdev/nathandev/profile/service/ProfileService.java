package com.nathdev.nathandev.profile.service;

import com.nathdev.nathandev.common.enums.Language;
import com.nathdev.nathandev.common.exceptions.classes.ResourceNotFoundException;
import com.nathdev.nathandev.profile.ProfileRepository;
import com.nathdev.nathandev.profile.dto.ProfileResponse;
import com.nathdev.nathandev.profile.entity.Profile;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final ProfileRepository profileRepository;

//    public List<ProfileResponse> getAllProfiles() {
//
//    }

    public ProfileResponse getProfileIsViewHero(Language language) {
        Profile profile = profileRepository.findByViewHero(true)
                .orElseThrow(() -> new ResourceNotFoundException("Profile not found"));

        return toProfileResponse(profile, language);
    }

    private ProfileResponse toProfileResponse(Profile profile, Language lang) {
        return new ProfileResponse(
                lang == Language.FR
                        ? profile.getTitleFr()
                        : profile.getTitleEn(),
                profile.getExperience(),
                lang == Language.FR
                        ? profile.getTimeFr()
                        : profile.getTimeEn()

        );
    }
}
