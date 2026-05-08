package com.example.gestiontareas.repository;

import com.example.gestiontareas.model.Task;
import com.example.gestiontareas.model.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByStatus(TaskStatus status);

    List<Task> findByTitleContaining(String title);
}