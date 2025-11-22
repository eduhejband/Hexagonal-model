package com.example.DevLabApplication.infrastructure.persistent;

import com.example.DevLabApplication.domain.task.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataTaskRepository extends JpaRepository<Task, Long> {
}
