package com.dependencyrisk.platform.project;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.dependencyrisk.platform.user.User;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    List<Project> findAllByUser(User user);

    Optional<Project> findByIdAndUser(Long id, User user);
}
