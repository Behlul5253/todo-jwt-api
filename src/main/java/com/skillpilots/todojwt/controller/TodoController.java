package com.skillpilots.todojwt.controller;

import com.skillpilots.todojwt.model.Todo;
import com.skillpilots.todojwt.repository.TodoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/todos")
public class TodoController {
    private final TodoRepository todoRepository;

    public TodoController(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    @GetMapping
    public List<Todo> list(Principal principal) {
        return todoRepository.findByOwnerUsername(principal.getName());
    }

    @PostMapping
    public Todo create(@RequestBody Map<String, Object> body, Principal principal) {
        Todo todo = new Todo();
        todo.setTitle(String.valueOf(body.getOrDefault("title", "")));
        todo.setCompleted(Boolean.parseBoolean(String.valueOf(body.getOrDefault("completed", "false"))));
        todo.setOwnerUsername(principal.getName());
        return todoRepository.save(todo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Todo> update(@PathVariable Long id, @RequestBody Map<String, Object> body, Principal principal) {
        return todoRepository.findByIdAndOwnerUsername(id, principal.getName())
                .map(todo -> {
                    if (body.containsKey("title")) todo.setTitle(String.valueOf(body.get("title")));
                    if (body.containsKey("completed")) todo.setCompleted(Boolean.parseBoolean(String.valueOf(body.get("completed"))));
                    return ResponseEntity.ok(todoRepository.save(todo));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id, Principal principal) {
        return todoRepository.findByIdAndOwnerUsername(id, principal.getName())
                .map(todo -> {
                    todoRepository.delete(todo);
                    return ResponseEntity.ok(Map.of("deleted", id));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
