package com.example.taskmanager.service;


import com.example.taskmanager.model.Task;
import org.springframework.stereotype.Service;


import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;


@Service
public class TaskService {
    private final ConcurrentMap<Long, Task> tasks = new ConcurrentHashMap<>();


    public Collection<Task> getAllTasks() {
        return tasks.values();
    }


    public Task addTask(Task task) {
        tasks.put(task.getId(), task);
        return task;
    }


    public boolean deleteTask(Long id) {
        return tasks.remove(id) != null;
    }


    public void clearAll() {
        tasks.clear();
    }
}