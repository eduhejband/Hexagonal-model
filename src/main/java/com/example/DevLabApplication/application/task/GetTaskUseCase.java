package com.example.DevLabApplication.application.task;

import com.example.DevLabApplication.domain.task.Task;
import com.example.DevLabApplication.domain.task.TaskRepository;
import org.springframework.stereotype.Service;

@Service
public class GetTaskUseCase {

    private final TaskRepository taskRepository;

    public GetTaskUseCase(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task getById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task não encontrada: " + id));
    }
}
