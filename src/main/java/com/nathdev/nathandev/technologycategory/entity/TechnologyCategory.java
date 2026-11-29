package com.nathdev.nathandev.technologycategory.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(
        name = "technology_categories",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_technology_category_name_fr",
                        columnNames = "name_fr"
                ),
                @UniqueConstraint(
                        name = "uk_technology_category_name_en",
                        columnNames = "name_en"
                ),
                @UniqueConstraint(
                        name = "uk_technology_category_slug",
                        columnNames = "slug"
                )
        }
)
public class TechnologyCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name_fr", nullable = false, length = 80)
    private String nameFr;

    @Column(name = "name_en", nullable = false, length = 80)
    private String nameEn;

    @Column(name = "slug", nullable = false, length = 100)
    private String slug;


    @Column(name = "description_fr", length = 500)
    private String descriptionFr;

    @Column(name = "description_en", length = 500)
    private String descriptionEn;

    protected TechnologyCategory() {
    }

    public TechnologyCategory(
            String nameFr,
            String nameEn,
            String slug,
            String descriptionFr,
            String descriptionEn
    ) {
        this.nameFr = nameFr;
        this.nameEn = nameEn;
        this.slug = slug;
        this.descriptionFr = descriptionFr;
        this.descriptionEn = descriptionEn;
    }

    public void update(
            String nameFr,
            String nameEn,
            String slug,
            String descriptionFr,
            String descriptionEn
    ) {
        this.nameFr = nameFr;
        this.nameEn = nameEn;
        this.slug = slug;
        this.descriptionFr = descriptionFr;
        this.descriptionEn = descriptionEn;
    }

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
