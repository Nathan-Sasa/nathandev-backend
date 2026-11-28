package com.nathdev.nathandev.project.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@Table(name = "projects")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @UuidGenerator
    @Column(nullable = false, unique = true)
    private UUID uuid;

    @Column(nullable = false)
    private String slug;

    @Column(name="title_fr", nullable = false)
    private String titleFr;
    @Column(name="title_en", nullable = false)
    private String titleEn;

    @Column(name="description_fr", nullable = false)
    private String descriptionFr;
    @Column(name="description_en", nullable = false)
    private String descriptionEn;

    @Column(name="content_fr", nullable = false)
    private String contentFr;
    @Column(name="content_en", nullable = false)
    private String contentEn;

    @Column(name = "demo_url")
    private String demoUrl;

    @Column(name = "repository_url")
    private String repositoryUrl;

    @Column(nullable = false)
    private boolean featured;

    @Column(nullable = false)
    private boolean view;

    @Column(nullable = false)
    private String time;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    private void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    private void preUpdate() {
        updatedAt = LocalDateTime.now();
    }

}
