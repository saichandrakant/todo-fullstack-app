package com.todo.todolist.control;

import com.todo.todolist.Entity.Task;
import com.todo.todolist.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping
    public List<Task> getTasks() {
        return taskService.getAllTasks();
    }

    @PostMapping
    public Task addTask(@RequestBody Task task) {
        return taskService.addTask(task);
    }
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
    }
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id) {
        return taskService.updateTask(id);
    }
    @PutMapping("/edit/{id}")
    public Task editTask(
            @PathVariable Long id,
            @RequestBody Task updatedTask) {

        return taskService.editTask(id, updatedTask);
    }
}