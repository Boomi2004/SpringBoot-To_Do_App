package com.example.todoapp.controller;

import com.example.todoapp.model.Todo;
import com.example.todoapp.service.TodoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TodoController {

    private final TodoService service;

    public TodoController(TodoService service) {
        this.service = service;
    }

    // Display the home page with all todos
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("todos", service.getAllTodos()); // list of tasks
        model.addAttribute("todo", new Todo()); // form object for adding new task
        return "index"; // Thymeleaf template
    }

    // Add a new task
    @PostMapping("/add")
    public String addTodo(@ModelAttribute("todo") Todo todo) {
        service.addTodo(todo);
        return "redirect:/";
    }

    // Delete a task by ID
    @GetMapping("/delete/{id}")
    public String deleteTodo(@PathVariable Long id) {
        service.deleteTodo(id);
        return "redirect:/";
    }

    // Toggle completion status of a task
    @GetMapping("/toggle/{id}")
    public String toggleTodo(@PathVariable Long id) {
        service.toggleTodo(id);
        return "redirect:/";
    }
}
