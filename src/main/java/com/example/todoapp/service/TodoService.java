package com.example.todoapp.service;

import com.example.todoapp.model.Todo;
import com.example.todoapp.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TodoService {

    private final TodoRepository repository;

    public TodoService(TodoRepository repository) {
        this.repository = repository;
    }

    // Get all tasks
    public List<Todo> getAllTodos() {
        return repository.findAll();
    }

    // Add a new task
    public void addTodo(Todo todo) {
        todo.setCompleted(false); // default to not completed
        repository.save(todo);
    }

    // Delete a task
    public void deleteTodo(Long id) {
        repository.deleteById(id);
    }

    // Toggle completed status
    public void toggleTodo(Long id) {
        Optional<Todo> optionalTodo = repository.findById(id);
        if (optionalTodo.isPresent()) {
            Todo todo = optionalTodo.get();
            todo.setCompleted(!todo.isCompleted()); // toggle status
            repository.save(todo);
        }
    }
}
