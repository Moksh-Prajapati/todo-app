package com.example.todo.controller;

import com.example.todo.model.Todo;
import com.example.todo.service.TodoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

    private final TodoService service;

    public TodoController(TodoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Todo> getAll(@RequestParam(required = false) Boolean completed) {
        if (completed != null) {
            return service.getByStatus(completed);
        }
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Todo getById(@PathVariable String id) {
        return service.getById(id);
    }

    @PostMapping
    public Todo create(@Valid @RequestBody Todo todo) {
        return service.create(todo);
    }

    @PutMapping("/{id}")
    public Todo update(@PathVariable String id, @Valid @RequestBody Todo todo) {
        return service.update(id, todo);
    }

    @PatchMapping("/{id}/toggle")
    public Todo toggle(@PathVariable String id) {
        return service.toggleComplete(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }
}
