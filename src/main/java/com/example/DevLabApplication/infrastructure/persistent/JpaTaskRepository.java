package com.example.DevLabApplication.infrastructure.persistent;

import com.example.DevLabApplication.domain.task.Task;
import com.example.DevLabApplication.domain.task.TaskRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JpaTaskRepository implements TaskRepository {

    private final SpringDataTaskRepository springDataTaskRepository;

    public JpaTaskRepository(SpringDataTaskRepository springDataTaskRepository) {
        this.springDataTaskRepository = springDataTaskRepository;
    }

    @Override
    public Task save(Task task) {
        return springDataTaskRepository.save(task);
    }

    @Override
    public Optional<Task> findById(Long id) {
        return springDataTaskRepository.findById(id);
    }

    @Override
    public List<Task> findAll() {
        return springDataTaskRepository.findAll();
    }
}
