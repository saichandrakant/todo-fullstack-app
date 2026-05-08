package com.todo.todolist.service;

import com.todo.todolist.Entity.Task;
import com.todo.todolist.repo.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Task addTask(Task task) {
        return taskRepository.save(task);
    }
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
    public Task updateTask(Long id) {

        Task task = taskRepository.findById(id).orElse(null);

        if(task != null) {

            task.setCompleted(!task.isCompleted());

            return taskRepository.save(task);
        }

        return null;
    }
    public Task editTask(Long id, Task updatedTask) {

        Task task = taskRepository.findById(id).orElse(null);

        if(task != null) {

            task.setTitle(updatedTask.getTitle());

            return taskRepository.save(task);
        }

        return null;
    }
}