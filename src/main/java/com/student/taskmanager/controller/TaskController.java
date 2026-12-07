
package com.student.taskmanager.controller;

import com.student.taskmanager.entity.Task;
import com.student.taskmanager.service.TaskService;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Display all tasks
    @GetMapping
    public String listTasks(Model model) {
        model.addAttribute("tasks", taskService.getAllTasks());
        return "tasks";
    }

    // Open add task form
    @GetMapping("/new")
    public String newTask(Model model) {
        model.addAttribute("task", new Task());
        return "task-form";
    }

    // Save task
    @PostMapping("/save")
    public String saveTask(
            @Valid @ModelAttribute("task") Task task,
            BindingResult result) {

        if (result.hasErrors()) {
            return "task-form";
        }

        taskService.saveTask(task);
        return "redirect:/tasks";
    }

    // Edit task
    @GetMapping("/edit/{id}")
    public String editTask(@PathVariable Long id, Model model) {
        Task task = taskService.getTaskById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid task ID"));

        model.addAttribute("task", task);
        return "task-form";
    }

    // Delete task
    @PostMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return "redirect:/tasks";
    }

    // Mark task as completed
    @PostMapping("/complete/{id}")
    public String completeTask(@PathVariable Long id) {
        Task task = taskService.getTaskById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid task ID"));

        task.setStatus(
                com.student.taskmanager.entity.TaskStatus.COMPLETED
        );

        taskService.saveTask(task);

        return "redirect:/tasks";
    }
}
