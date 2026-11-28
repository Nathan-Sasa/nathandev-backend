package com.nathdev.nathandev.project.repository;

import com.nathdev.nathandev.project.entity.Project;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectRepository extends JpaRepository<@NonNull Project, @NonNull Long> {

}
