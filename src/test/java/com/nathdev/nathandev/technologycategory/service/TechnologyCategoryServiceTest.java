package com.nathdev.nathandev.technologycategory.service;

import com.nathdev.nathandev.common.enums.Language;
import com.nathdev.nathandev.common.exceptions.classes.ResourceAlreadyExistsException;
import com.nathdev.nathandev.common.utils.TextUtilsService;
import com.nathdev.nathandev.technologycategory.dto.TechnologyCategoryRequest;
import com.nathdev.nathandev.technologycategory.dto.TechnologyCategoryResponse;
import com.nathdev.nathandev.technologycategory.entity.TechnologyCategory;
import com.nathdev.nathandev.technologycategory.repository.TechnologyCategoryRepository;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TechnologyCategoryServiceTest {

    @Mock
    private TechnologyCategoryRepository technologyCategoryRepository;

    @Mock
    private TextUtilsService  textUtilsService;

    @InjectMocks
    private TechnologyCategoryService technologyCategoryService;

    @Test
    public void shouldCreateTechnologyCategorySuccessfully(){

        //Arrange preparation
        TechnologyCategoryRequest request = new TechnologyCategoryRequest(
                "Frontend",
                "Frontend",
                "Technologies de développement frontend",
                "Frontend development technologies"
        );

        when(technologyCategoryRepository.existsByNameFrIgnoreCase("Frontend"))
                .thenReturn(false);

        when(technologyCategoryRepository.existsByNameEnIgnoreCase("Frontend"))
                .thenReturn(false);

        when(textUtilsService.generateSlug("Frontend"))
                .thenReturn("frontend");

        when(technologyCategoryRepository.existsBySlugIgnoreCase("frontend"))
                .thenReturn(false);

        when(technologyCategoryRepository.save(any(TechnologyCategory.class)))
                .thenAnswer(
                        invocation -> {
                            TechnologyCategory category = invocation.getArgument(0);
                            ReflectionTestUtils.setField(category, "id", 1L);
                            return category;
                        }
                );

        // Act - Exécution
        TechnologyCategoryResponse response =
                technologyCategoryService.create(request, Language.EN);


        // Assert - Vérification
        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("Frontend", response.name());
        assertEquals("frontend", response.slug());
        assertEquals(
                "Frontend development technologies",
                response.description()
        );

        verify(technologyCategoryRepository).save(any(TechnologyCategory.class));
    }

    @Test
    void shouldThrowExceptionWhenFrenchNameAlreadyExists() {

        // Arrange
        TechnologyCategoryRequest request = new TechnologyCategoryRequest(
                "Frontend",
                "Frontend",
                "Technologies frontend",
                "Frontend technologies"
        );

        when(technologyCategoryRepository.existsByNameFrIgnoreCase("Frontend"))
                .thenReturn(true);

        // Act & Assert
        assertThrows(
                ResourceAlreadyExistsException.class,
                () -> technologyCategoryService.create(request, Language.FR)
        );

        verify(technologyCategoryRepository, never())
                .save(any(TechnologyCategory.class));

        verifyNoInteractions(textUtilsService);
    }

    @Test
    void shouldThrowExceptionWhenEnglishNameAlreadyExists() {

        // Arrange
        TechnologyCategoryRequest request = new TechnologyCategoryRequest(
                "Frontend",
                "Frontend",
                "Technologies frontend",
                "Frontend technologies"
        );

        when(technologyCategoryRepository.existsByNameFrIgnoreCase("Frontend"))
                .thenReturn(false);

        when(technologyCategoryRepository.existsByNameEnIgnoreCase("Frontend"))
                .thenReturn(true);

        // Act & Assert
        assertThrows(
                ResourceAlreadyExistsException.class,
                () -> technologyCategoryService.create(request, Language.EN)
        );

        verify(technologyCategoryRepository, never())
                .save(any(TechnologyCategory.class));

        verifyNoInteractions(textUtilsService);
    }

    @Test
    void shouldThrowExceptionWhenSlugAlreadyExists() {

        // Arrange
        TechnologyCategoryRequest request = new TechnologyCategoryRequest(
                "Frontend",
                "Frontend",
                "Technologies frontend",
                "Frontend technologies"
        );

        when(technologyCategoryRepository.existsByNameFrIgnoreCase("Frontend"))
                .thenReturn(false);

        when(technologyCategoryRepository.existsByNameEnIgnoreCase("Frontend"))
                .thenReturn(false);

        when(textUtilsService.generateSlug("Frontend"))
                .thenReturn("frontend");

        when(technologyCategoryRepository.existsBySlugIgnoreCase("frontend"))
                .thenReturn(true);

        // Act & Assert
        assertThrows(
                ResourceAlreadyExistsException.class,
                () -> technologyCategoryService.create(request, Language.FR)
        );

        verify(technologyCategoryRepository, never())
                .save(any(TechnologyCategory.class));
    }
}
