package com.nathdev.nathandev.technologycategory.repository;

import com.nathdev.nathandev.technologycategory.entity.TechnologyCategory;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TechnologyCategoryRepository
extends JpaRepository<@NonNull TechnologyCategory, @NonNull Long> {

    Optional<TechnologyCategory> findBySlug(String slug);

    boolean existsByNameFrIgnoreCase(String nameFr);

    boolean existsByNameEnIgnoreCase(String nameEn);

    boolean existsBySlugIgnoreCase(String slug);

    boolean existsByNameFrIgnoreCaseAndIdNot(
            String nameFr, Long id
    );

    boolean existsByNameEnIgnoreCaseAndIdNot(
            String nameEn, Long id
    );

    boolean existsBySlugIgnoreCaseAndIdNot(
            String slug, Long id
    );

}
