package com.nathdev.nathandev.profile.entity;

import com.nathdev.nathandev.technology.entity.Technology;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@Table(
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_profile_title_fr",
                        columnNames = "title_fr"
                ),
                @UniqueConstraint(
                        name = "uk_profile_title_en",
                        columnNames = "title_en"
                ),
                @UniqueConstraint(
                        name = "uk_profile_slug",
                        columnNames = "slug"
                )
        }
)
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String slug;

    @Column(
            name = "title_fr",
            unique = true,
            length = 80, nullable = false
    )
    private String titleFr;

    @Column(
            name = "title_en",
            unique = true,
            length = 80,
            nullable = false
    )
    private String titleEn;

    @Column(
            nullable = false
    )
    private Integer experience;

    @Column(
            name = "time_fr",
            length = 15,
            nullable = false
    )
    private String timeFr;

    @Column(
            name = "time_en",
            length = 15,
            nullable = false
    )
    private String timeEn;

    private boolean feature;

    @Column(name = "view_in_hero")
    private boolean viewHero;

    protected Profile() {

    }

    public Profile(
            String slug,
            String titleFr,
            String titleEn,
            Integer experience,
            String timeFr,
            String timeEn,
            boolean feature,
            boolean viewHero
    ){
        this.slug = slug;
        this.titleFr = titleFr;
        this.titleEn = titleEn;
        this.experience = experience;
        this.timeFr = timeFr;
        this.timeEn = timeEn;
        this.feature = feature;
        this.viewHero = viewHero;
    }

    @ManyToMany
    @JoinTable(
            name = "profile_technology",
            joinColumns = @JoinColumn(name = "profile_id"),
            inverseJoinColumns = @JoinColumn(name = "technology_id")
    )
    private Set<Technology> technologies = new HashSet<>();

//    @OneToMany(
//            mappedBy = "profile"
//    )
//    private Set<Technology> technologies = new HashSet<>();

}
