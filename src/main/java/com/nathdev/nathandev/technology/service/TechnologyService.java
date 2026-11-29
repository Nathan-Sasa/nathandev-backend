package com.nathdev.nathandev.technology.service;

import com.nathdev.nathandev.technology.dto.TechnologyResponse;
import com.nathdev.nathandev.technology.entity.Technology;
import com.nathdev.nathandev.technology.repository.TechnologyRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TechnologyService {

    private final TechnologyRepository technologyRepository;

    public List<TechnologyResponse> getTechnologies() {

        return technologyRepository
                .findAll()
                .stream()
                .map(this::toTechnologyResponse)
                .toList();
    }

    public List<TechnologyResponse> getTechnologiesByFeature(boolean isFeature) {
        return technologyRepository
                .findAllByFeature(isFeature)
                .stream()
                .map(this::toTechnologyResponse)
                .toList();
    }

    public List<TechnologyResponse> getTechnologiesByViewHero(boolean isViewHero) {
        return technologyRepository
                .findAllByViewHero(isViewHero)
                .stream()
                .map(this::toTechnologyResponse)
                .toList();
    }

    public List<TechnologyResponse> getTechnologiesByFeatureAndViewHero(boolean isFeature, boolean isViewHero) {
        return technologyRepository
                .findAllByFeatureAndViewHero(isFeature, isViewHero)
                .stream()
                .map(this::toTechnologyResponse)
                .toList();
    }


    private TechnologyResponse toTechnologyResponse(Technology technology) {
        return new TechnologyResponse(
                technology.getUuid(),
                technology.getSlug(),
                technology.getName(),
                technology.getIcon()
        );
    }
}
