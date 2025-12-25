package com.smarttasker.service;

import org.springframework.stereotype.Service;

import com.smarttasker.model.Task;
import com.smarttasker.repository.TaskRepository;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepo;

    public TaskService(TaskRepository taskRepo) {
        this.taskRepo = taskRepo;
    }

    public List<Task> getAllTasks() {
        return taskRepo.findAll();
    }

    public Task createTask(Task task) {
        return taskRepo.save(task);
    }

    public void deleteTask(Long id) {
        taskRepo.deleteById(id);
    }

    public Task updateTask(Long id, Task updatedTask) {
        Task task = taskRepo.findById(id).orElseThrow();
        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        task.setDueDate(updatedTask.getDueDate());
        task.setUserEmail(updatedTask.getUserEmail());
        task.setUserPhone(updatedTask.getUserPhone());
        task.setCompleted(updatedTask.isCompleted());
        return taskRepo.save(task);
    }
}