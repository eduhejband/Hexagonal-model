package com.example.DevLabApplication.application.task;

import com.example.DevLabApplication.domain.task.Task;
import com.example.DevLabApplication.domain.task.TaskRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateTaskUseCase {

    private final TaskRepository taskRepository;

    public CreateTaskUseCase(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task create(String title, String description) {
        Task task = new Task();
        task.setTitle(title);
        task.setDescription(description);
        task.setStatus(Task.Status.TODO);
        return taskRepository.save(task);
    }
}

