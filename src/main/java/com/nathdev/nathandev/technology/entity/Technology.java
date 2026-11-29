package com.nathdev.nathandev.technology.entity;

import com.nathdev.nathandev.profile.entity.Profile;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@Table(name = "technologies")
public class Technology {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToMany(mappedBy = "technologies")
    private Set<Profile> profiles = new HashSet<>();
}
