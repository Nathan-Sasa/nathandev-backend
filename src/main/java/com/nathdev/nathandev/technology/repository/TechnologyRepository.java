package com.nathdev.nathandev.technology.repository;

import com.nathdev.nathandev.technology.entity.Technology;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TechnologyRepository extends JpaRepository <@NonNull Technology, @NonNull Long> {

}
