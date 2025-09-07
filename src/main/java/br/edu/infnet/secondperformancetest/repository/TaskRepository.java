package br.edu.infnet.secondperformancetest.repository;

import br.edu.infnet.secondperformancetest.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {}
