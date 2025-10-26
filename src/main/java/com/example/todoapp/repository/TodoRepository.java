package com.example.todoapp.repository;

import com.example.todoapp.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for Todo entities.
 * Provides CRUD operations.
 */
@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {
}
