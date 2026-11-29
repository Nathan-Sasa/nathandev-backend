package com.nathdev.nathandev.technology.entity;

import com.nathdev.nathandev.profile.entity.Profile;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Getter
@Setter
@Table(
        name = "technologies",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_technology_name",
                        columnNames = "name"
                ),
                @UniqueConstraint(
                        name = "uk_technology_slug",
                        columnNames = "slug"
                )
        }
)
public class Technology {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @UuidGenerator
    private UUID uuid;

    private String name;

    private String slug;

    private String icon;

    private boolean feature;

    private boolean viewHero;

//    private String description;



    @ManyToMany(mappedBy = "technologies")
    private Set<Profile> profiles = new HashSet<>();
}
