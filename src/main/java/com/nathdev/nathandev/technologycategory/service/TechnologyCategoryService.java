package com.nathdev.nathandev.technologycategory.service;

import com.nathdev.nathandev.common.enums.Language;
import com.nathdev.nathandev.common.exceptions.classes.ResourceAlreadyExistsException;
import com.nathdev.nathandev.common.exceptions.classes.ResourceNotFoundException;
import com.nathdev.nathandev.common.utils.TextUtilsService;
import com.nathdev.nathandev.technologycategory.dto.TechnologyCategoryRequest;
import com.nathdev.nathandev.technologycategory.dto.TechnologyCategoryResponse;
import com.nathdev.nathandev.technologycategory.entity.TechnologyCategory;
import com.nathdev.nathandev.technologycategory.repository.TechnologyCategoryRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TechnologyCategoryService {

    private final TechnologyCategoryRepository technologyCategoryRepository;
    private final TextUtilsService textUtilsService;

    @Transactional
    public TechnologyCategoryResponse create(TechnologyCategoryRequest request, Language language) {

        validateName(request);

        String slug = textUtilsService.generateSlug(request.nameFr());

        validateUniqueSlug(slug);

        TechnologyCategory category = new TechnologyCategory(
                request.nameFr(),
                request.nameEn(),
                slug,
                request.descriptionFr(),
                request.descriptionEn()
        );

        TechnologyCategory savedCategory = technologyCategoryRepository.save(category);

        return toResponse(savedCategory, language);
    }


    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public List<TechnologyCategoryResponse> getAll(Language language) {

        return technologyCategoryRepository.findAll()
                .stream()
                .map(category -> toResponse(category, language))
                .toList();
    }

    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public TechnologyCategoryResponse getById(
            Long id,
            Language language
    ) {

        TechnologyCategory category = technologyCategoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Technology category not found with id:" + id
                ));

        return toResponse(category, language);
    }

    private TechnologyCategoryResponse toResponse (TechnologyCategory category, Language lang) {
        return new TechnologyCategoryResponse(
                category.getId(),
                lang == Language.FR
                        ? category.getNameFr()
                        : category.getNameEn(),
                category.getSlug(),
                lang == Language.FR
                        ? category.getDescriptionFr()
                        : category.getDescriptionEn()
        );
    }


    private void validateName(TechnologyCategoryRequest request) {
        if (technologyCategoryRepository.existsByNameFrIgnoreCase(request.nameFr())) {
            throw new ResourceAlreadyExistsException(
                    "A technology category with this French name already exists"
            );
        }

        if (technologyCategoryRepository.existsByNameEnIgnoreCase(request.nameEn())) {
            throw new ResourceAlreadyExistsException(
                    "A technology category with this English name already exists"
            );
        }
    }

    private void validateUniqueSlug(String slug) {

        if (technologyCategoryRepository.existsBySlugIgnoreCase(slug)) {
            throw new ResourceAlreadyExistsException(
                    "A technology category with this slug already exists"
            );
        }
    }
}
