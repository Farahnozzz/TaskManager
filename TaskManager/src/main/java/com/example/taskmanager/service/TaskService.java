package com.example.taskmanager.service;

import com.example.taskmanager.exception.ResourceNotFoundException;
import com.example.taskmanager.model.Task;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class TaskService {

    private final Map<Integer, Task> tasks = new HashMap<>();

    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks.values());
    }

    public Task addTask(Task task) {
        tasks.put(task.getId(), task);
        return task;
    }

    public void deleteTask(int id) {
        if (!tasks.containsKey(id)) {
            throw new ResourceNotFoundException("Task with ID " + id + " not found");
        }
        tasks.remove(id);
    }
}
