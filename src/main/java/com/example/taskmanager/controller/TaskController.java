package com.example.taskmanager.controller;


import com.example.taskmanager.exception.BadRequestException;
import com.example.taskmanager.model.Task;
import com.example.taskmanager.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.Collection;


@RestController
@RequestMapping("/tasks")
public class TaskController {


    private final TaskService taskService;


    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }


    @GetMapping
    public ResponseEntity<Collection<Task>> getAllTasks() {
        return ResponseEntity.ok(taskService.getAllTasks());
    }


    @PostMapping
    public ResponseEntity<Task> addTask(@RequestBody Task task) {
        if (task.getId() == null || task.getName() == null || task.getName().isBlank()) {
            throw new BadRequestException("Task must have an id and non-empty name.");
        }
        Task created = taskService.addTask(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable Long id) {
        boolean removed = taskService.deleteTask(id);
        if (!removed) {
            throw new BadRequestException("Task with id " + id + " not found.");
        }
        return ResponseEntity.noContent().build();
    }
}