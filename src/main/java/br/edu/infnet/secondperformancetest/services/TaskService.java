package br.edu.infnet.secondperformancetest.services;

import br.edu.infnet.secondperformancetest.dto.TaskRequest;
import br.edu.infnet.secondperformancetest.entities.Task;
import br.edu.infnet.secondperformancetest.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository repo;
    public TaskService(TaskRepository repo) { this.repo = repo; }

    public List<Task> list() { return repo.findAll(); }

    public Task get(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResourceNotFound("Task %d not found".formatted(id)));
    }

    @Transactional
    public Task create(TaskRequest in) {
        Task t = Task.builder()
                .title(in.title())
                .description(in.description())
                .done(in.done())
                .build();
        return repo.save(t);
    }

    @Transactional
    public Task update(Long id, TaskRequest in) {
        Task t = get(id);
        t.setTitle(in.title());
        t.setDescription(in.description());
        t.setDone(in.done());
        return t; // JPA dirty checking
    }

    @Transactional
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new ResourceNotFound("Task %d not found".formatted(id));
        repo.deleteById(id);
    }

    public static class ResourceNotFound extends RuntimeException {
        public ResourceNotFound(String m) { super(m); }
    }
}
