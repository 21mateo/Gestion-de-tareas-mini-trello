package com.example.gestiontareas.repository;

import com.example.gestiontareas.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}