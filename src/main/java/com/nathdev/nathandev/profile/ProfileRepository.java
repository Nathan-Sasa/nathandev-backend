package com.nathdev.nathandev.profile;

import com.nathdev.nathandev.profile.entity.Profile;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProfileRepository extends JpaRepository<@NonNull Profile, @NonNull Long> {

    Optional<Profile> findByViewHero(boolean viewHero);

    boolean existsByTitleFrIgnoreCase(String titleFr);
    boolean existsByTitleEnIgnoreCase(String name);
    boolean existsBySlugIgnoreCase(String slug);
}
