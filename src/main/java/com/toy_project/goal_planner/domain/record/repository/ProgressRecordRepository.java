package com.toy_project.goal_planner.domain.record.repository;

import com.toy_project.goal_planner.domain.record.entity.ProgressRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProgressRecordRepository extends JpaRepository<ProgressRecord, Long> {
}
