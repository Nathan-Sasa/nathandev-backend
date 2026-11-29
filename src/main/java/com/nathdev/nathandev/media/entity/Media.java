package com.nathdev.nathandev.media.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_media_name",
                        columnNames = "name"
                ),
                @UniqueConstraint(
                        name = "uk_media_icon",
                        columnNames = "icon"
                ),
                @UniqueConstraint(
                        name = "media_link",
                        columnNames = "link"
                )
        }
)
public class Media {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;

    @Column(name = "user_name")
    private String userName;

    private String icon;

    private String link;

    protected Media() {}

    public Media(
            String name,
            String userName,
            String icon,
            String link
    ) {
        this.name = name;
        this.userName = userName;
        this.icon = icon;
        this.link = link;
    }

    public void update(
            String name,
            String userName,
            String icon,
            String link
    ){
        this.name = name;
        this.userName = userName;
        this.icon = icon;
        this.link = link;
    }

    LocalDateTime createdAt;
    LocalDateTime updatedAt;

    @PrePersist
    public void prePersist(){
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate(){
        updatedAt = LocalDateTime.now();
    }
}
