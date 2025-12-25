package com.smarttasker.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.smarttasker.model.Task;

import java.time.LocalDateTime;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByDueDateBetween(LocalDateTime from, LocalDateTime to);
}

