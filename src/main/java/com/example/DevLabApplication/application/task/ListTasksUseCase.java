package com.example.DevLabApplication.application.task;

import com.example.DevLabApplication.domain.task.Task;
import com.example.DevLabApplication.domain.task.TaskRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListTasksUseCase {

    private final TaskRepository taskRepository;

    public ListTasksUseCase(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Cacheable("tasks")
    public List<Task> listAll() {
        simulateHeavyWork();
        return taskRepository.findAll();
    }

    private void simulateHeavyWork() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException ignored) {
        }
    }
}
