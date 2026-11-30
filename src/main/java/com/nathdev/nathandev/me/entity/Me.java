package com.nathdev.nathandev.me.entity;

import com.nathdev.nathandev.common.enums.Available;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Me {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 50, nullable = false)
    private String name;

    @Column(name = "last_name", length = 50, nullable = false)
    private String lastName;

    @Column(name = "full_name", length = 50, nullable = false)
    private String fullName;

    @Column(length = 50, nullable = false)
    private String pseudo;

    @Column(name = "bio_fr", length = 250, nullable = false)
    private String bioFr;

    @Column(name = "bio_en", length = 250, nullable = false)
    private String bioEn;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Available status;

    @Column(name = "salutation_fr", length = 30, nullable = false)
    private String salutationFr;

    @Column(name = "Salutation_en", length = 30, nullable = false)
    private String salutationEn;

    private String avatar;

    private boolean feature;

    protected Me() {
    }

    public Me(
            String name,
            String lastName,
            String fullName,
            String pseudo,
            String bioFr,
            String bioEn,
            Available status,
            String salutationFr,
            String salutationEn,
            String avatar,
            boolean feature
    ){
        this.name = name;
        this.lastName = lastName;
        this.fullName = fullName;
        this.pseudo = pseudo;
        this.bioFr = bioFr;
        this.bioEn = bioEn;
        this.status = status;
        this.salutationFr = salutationFr;
        this.salutationEn = salutationEn;
        this.avatar = avatar;
        this.feature = feature;
    }

    public void update(Me me){
        this.name = me.name;
        this.lastName = me.lastName;
        this.fullName = me.fullName;
        this.pseudo = me.pseudo;
        this.bioFr = me.bioFr;
        this.bioEn = me.bioEn;
        this.status = me.status;
        this.salutationFr = me.salutationFr;
        this.salutationEn = me.salutationEn;
        this.avatar = me.avatar;
        this.feature = me.feature;
    }

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Column(nullable = true)
    private LocalDateTime revokedAt;

    @PrePersist
    public void prePersist(){
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate(){
        this.updatedAt = LocalDateTime.now();
    }

    public void revoke(){
        this.revokedAt = LocalDateTime.now();
    }
}
