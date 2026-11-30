package com.nathdev.nathandev.profile.service;

import com.nathdev.nathandev.common.enums.Language;
import com.nathdev.nathandev.common.exceptions.classes.ResourceAlreadyExistsException;
import com.nathdev.nathandev.common.exceptions.classes.ResourceNotFoundException;
import com.nathdev.nathandev.common.utils.TextUtilsService;
import com.nathdev.nathandev.me.entity.Me;
import com.nathdev.nathandev.profile.ProfileRepository;
import com.nathdev.nathandev.profile.dto.ProfileRequest;
import com.nathdev.nathandev.profile.dto.ProfileResponse;
import com.nathdev.nathandev.profile.entity.Profile;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final ProfileRepository profileRepository;
    private final TextUtilsService textUtilsService;


    @Transactional
    public ProfileResponse createProfile(ProfileRequest request, Language lang) {

        validateTitle(request);

        String slug = textUtilsService.generateSlug(request.titleFr());

        validateUniqueSlug(slug);

        removeFeature();

        Profile profile = new Profile(
                slug,
                request.titleFr(),
                request.titleEn(),
                request.experience(),
                request.timeFr(),
                request.timeEn(),
                request.feature(),
                request.viewHero()
        );

        Profile savedProfile = profileRepository.save(profile);

        return toProfileResponse(savedProfile, lang);
    }


    public ProfileResponse getProfileIsViewHero(Language language) {
        Profile profile = profileRepository.findByViewHero(true)
                .orElseThrow(() -> new ResourceNotFoundException("Profile not found"));

        return toProfileResponse(profile, language);
    }

    private ProfileResponse toProfileResponse(Profile profile, Language lang) {
        return new ProfileResponse(

                profile.getSlug(),

                lang == Language.FR
                        ? profile.getTitleFr()
                        : profile.getTitleEn(),

                profile.getExperience(),

                lang == Language.FR
                        ? profile.getTimeFr()
                        : profile.getTimeEn()

        );
    }



    private void validateTitle(ProfileRequest request) {
        if (profileRepository.existsByTitleFrIgnoreCase(request.titleFr())) {
            throw new ResourceAlreadyExistsException(
                    "A profile with this French title already exists"
            );
        }

        if (profileRepository.existsByTitleEnIgnoreCase(request.titleEn())) {
            throw new ResourceAlreadyExistsException(
                    "A profile with this English title already exists"
            );
        }
    }

    private void validateUniqueSlug(String slug) {

        if (profileRepository.existsBySlugIgnoreCase(slug)) {
            throw new ResourceAlreadyExistsException(
                    "A profile with this slug already exists"
            );
        }
    }

    @Transactional
    public void removeFeature() {

        Optional<Profile> currentProfileHero = profileRepository.findByViewHero(true);

        if (currentProfileHero.isPresent()) {
            currentProfileHero.ifPresent(profile -> {profile.setViewHero(false);});
            profileRepository.save(currentProfileHero.get());
        };
    }
}
