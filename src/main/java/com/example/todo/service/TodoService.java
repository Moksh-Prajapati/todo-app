package com.example.todo.service;

import com.example.todo.exception.TodoNotFoundException;
import com.example.todo.model.Todo;
import com.example.todo.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TodoService {

    private final TodoRepository repository;

    public TodoService(TodoRepository repository) {
        this.repository = repository;
    }

    public List<Todo> getAll() {
        return repository.findAll();
    }

    public List<Todo> getByStatus(boolean completed) {
        return repository.findByCompleted(completed);
    }

    public Todo getById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new TodoNotFoundException(id));
    }

    public Todo create(Todo todo) {
        todo.setId(null); // ensure Mongo generates a fresh id
        todo.setCreatedAt(LocalDateTime.now());
        todo.setCompleted(false);
        return repository.save(todo);
    }

    public Todo update(String id, Todo updated) {
        Todo existing = getById(id);
        existing.setTitle(updated.getTitle());
        existing.setCompleted(updated.isCompleted());
        return repository.save(existing);
    }

    public Todo toggleComplete(String id) {
        Todo existing = getById(id);
        existing.setCompleted(!existing.isCompleted());
        return repository.save(existing);
    }

    public void delete(String id) {
        if (!repository.existsById(id)) {
            throw new TodoNotFoundException(id);
        }
        repository.deleteById(id);
    }
}
