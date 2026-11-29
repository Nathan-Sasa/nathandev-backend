package com.nathdev.nathandev.me.repository;

import com.nathdev.nathandev.me.entity.Me;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MeRepository extends JpaRepository<@NonNull Me, @NonNull Long> {

    List<Me> findAllByRevokedAtIsNull();
    List<Me> findAllByRevokedAtIsNotNull();

    Optional<Me> existsByFeature(boolean feature);
    Optional<Me> findByFeature(boolean feature);
}
