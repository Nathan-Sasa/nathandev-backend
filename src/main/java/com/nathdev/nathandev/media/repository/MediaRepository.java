package com.nathdev.nathandev.media.repository;


import com.nathdev.nathandev.media.entity.Media;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MediaRepository extends JpaRepository<@NonNull Media, @NonNull Long> {

    boolean existsByNameIgnoreCase(@NonNull String name);
    boolean existsByLinkIgnoreCase(@NonNull String link);
    boolean existsByNameAndLinkIgnoreCase(@NonNull String name, @NonNull String link);
    boolean existsByIconIgnoreCase(@NonNull String icon);
}
