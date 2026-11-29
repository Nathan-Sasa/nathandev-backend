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
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title_fr", unique = true)
    private String titleFr;

    @Column(name = "title_en", unique = true)
    private String titleEn;

    private Integer experience;

    @Column(name = "time_fr", length = 15, nullable = false)
    private String timeFr;

    @Column(name = "time_en", length = 15, nullable = false)
    private String timeEn;

    private boolean feature;

    @Column(name = "view_in_hero")
    private boolean viewHero;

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
