package com.example.DevLabApplication.web.task;


import com.example.DevLabApplication.application.task.CreateTaskUseCase;
import com.example.DevLabApplication.application.task.GetTaskUseCase;
import com.example.DevLabApplication.application.task.HeavyReportUseCase;
import com.example.DevLabApplication.application.task.ListTasksUseCase;
import com.example.DevLabApplication.domain.task.Task;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final CreateTaskUseCase createTaskUseCase;
    private final GetTaskUseCase getTaskUseCase;
    private final ListTasksUseCase listTasksUseCase;
    private final HeavyReportUseCase heavyReportUseCase;

    public TaskController(CreateTaskUseCase createTaskUseCase,
                          GetTaskUseCase getTaskUseCase,
                          ListTasksUseCase listTasksUseCase,
                          HeavyReportUseCase heavyReportUseCase) {
        this.createTaskUseCase = createTaskUseCase;
        this.getTaskUseCase = getTaskUseCase;
        this.listTasksUseCase = listTasksUseCase;
        this.heavyReportUseCase = heavyReportUseCase;
    }

    @PostMapping
    public ResponseEntity<Task> create(@RequestBody CreateTaskRequest request) {
        Task task = createTaskUseCase.create(request.getTitle(), request.getDescription());
        return ResponseEntity.ok(task);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getById(@PathVariable Long id) {
        Task task = getTaskUseCase.getById(id);
        return ResponseEntity.ok(task);
    }

    @GetMapping
    public ResponseEntity<List<Task>> listAll() {
        List<Task> tasks = listTasksUseCase.listAll();
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/heavy-report")
    public ResponseEntity<String> heavyReport() {
        byte[] report = heavyReportUseCase.generateHeavyReport();
        return ResponseEntity.ok("Report gerado com tamanho: " + report.length + " bytes");
    }
}
