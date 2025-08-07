package com.example.todobackend.controller;

import com.example.todobackend.model.Todo;
import com.example.todobackend.service.TodoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/todos")
@CrossOrigin(origins = "http://localhost:3000")
@Tag(name = "Todo", description = "Todo management APIs")
public class TodoController {
    
    @Autowired
    private TodoService todoService;
    
    @GetMapping
    @Operation(summary = "Get all todos", description = "Retrieve a list of all todos")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved todos",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = Todo.class)))
    })
    public ResponseEntity<List<Todo>> getAllTodos() {
        List<Todo> todos = todoService.getAllTodos();
        return ResponseEntity.ok(todos);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get todo by ID", description = "Retrieve a specific todo by its ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved todo",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = Todo.class))),
        @ApiResponse(responseCode = "404", description = "Todo not found")
    })
    public ResponseEntity<Todo> getTodoById(
            @Parameter(description = "ID of the todo to retrieve") 
            @PathVariable Long id) {
        Optional<Todo> todo = todoService.getTodoById(id);
        return todo.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    @Operation(summary = "Create a new todo", description = "Create a new todo with the provided details")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Todo created successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = Todo.class))),
        @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    public ResponseEntity<Todo> createTodo(
            @Parameter(description = "Todo object to create") 
            @Valid @RequestBody Todo todo) {
        Todo createdTodo = todoService.createTodo(todo);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTodo);
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Update a todo", description = "Update an existing todo with new details")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Todo updated successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = Todo.class))),
        @ApiResponse(responseCode = "404", description = "Todo not found"),
        @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    public ResponseEntity<Todo> updateTodo(
            @Parameter(description = "ID of the todo to update") 
            @PathVariable Long id,
            @Parameter(description = "Updated todo details") 
            @Valid @RequestBody Todo todoDetails) {
        Optional<Todo> updatedTodo = todoService.updateTodo(id, todoDetails);
        return updatedTodo.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PatchMapping("/{id}/toggle")
    @Operation(summary = "Toggle todo completion", description = "Toggle the completion status of a todo")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Todo completion status toggled successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = Todo.class))),
        @ApiResponse(responseCode = "404", description = "Todo not found")
    })
    public ResponseEntity<Todo> toggleTodoCompletion(
            @Parameter(description = "ID of the todo to toggle") 
            @PathVariable Long id) {
        Optional<Todo> toggledTodo = todoService.toggleTodoCompletion(id);
        return toggledTodo.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a todo", description = "Delete a todo by its ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Todo deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Todo not found")
    })
    public ResponseEntity<Void> deleteTodo(
            @Parameter(description = "ID of the todo to delete") 
            @PathVariable Long id) {
        boolean deleted = todoService.deleteTodo(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
} 