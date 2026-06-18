package com.toy_project.goal_planner.domain.milestone.repository;

import com.toy_project.goal_planner.domain.milestone.entity.Milestone;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MilestoneRepository extends JpaRepository<Milestone, Long> {
}
