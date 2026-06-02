package com.toy_project.goal_planner.domain.goal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.toy_project.goal_planner.domain.goal.entity.Goal;

public interface GoalRepository extends JpaRepository<Goal, Long> {
}
