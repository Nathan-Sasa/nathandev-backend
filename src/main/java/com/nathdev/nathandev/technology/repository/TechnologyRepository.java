package com.nathdev.nathandev.technology.repository;

import com.nathdev.nathandev.technology.entity.Technology;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TechnologyRepository extends JpaRepository <@NonNull Technology, @NonNull Long> {

    boolean existsByName(@NonNull String name);
    boolean existsBySlug(@NonNull String slug);

    List<Technology> findAllByFeatureAndViewHero(boolean isFeature, boolean isViewHero);
    List<Technology> findAllByFeature(boolean isFeature);
    List<Technology> findAllByViewHero(boolean viewHero);
}
