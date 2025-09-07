package br.edu.infnet.secondperformancetest.controllers;

import br.edu.infnet.secondperformancetest.dto.TaskRequest;
import br.edu.infnet.secondperformancetest.dto.TaskResponse;
import br.edu.infnet.secondperformancetest.entities.Task;
import br.edu.infnet.secondperformancetest.services.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {

    private final TaskService taskService;
    public TaskController(TaskService svc) { this.taskService = svc; }

    @GetMapping
    public List<TaskResponse> list() {
        return taskService.list().stream().map(this::toDto).toList();
    }

    @GetMapping("/{id}")
    public TaskResponse get(@PathVariable Long id) { return toDto(taskService.get(id)); }

    @PostMapping
    public ResponseEntity<TaskResponse> create(@RequestBody @Valid TaskRequest in) {
        Task created = taskService.create(in);
        return ResponseEntity
                .created(URI.create("/api/v1/tasks/" + created.getId()))
                .body(toDto(created));
    }

    @PutMapping("/{id}")
    public TaskResponse update(@PathVariable Long id, @RequestBody @Valid TaskRequest in) {
        return toDto(taskService.update(id, in));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { taskService.delete(id); }

    private TaskResponse toDto(Task t) {
        return new TaskResponse(t.getId(), t.getTitle(), t.getDescription(), t.isDone(), t.getCreatedAt(), t.getUpdatedAt());
    }
}
