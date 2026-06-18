package com.toy_project.goal_planner.domain.goal.repository;

import com.toy_project.goal_planner.domain.goal.entity.Goal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GoalRepository extends JpaRepository<Goal, Long> {
}
