package com.example.todobackend.config;

import com.example.todobackend.model.Todo;
import com.example.todobackend.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private TodoRepository todoRepository;

    @Override
    public void run(String... args) throws Exception {
        // Only add sample data if the repository is empty
        if (todoRepository.count() == 0) {
            addSampleData();
        }
    }

    private void addSampleData() {
        Todo todo1 = new Todo();
        todo1.setTitle("Learn Spring Boot");
        todo1.setDescription("Study Spring Boot fundamentals and create a simple REST API");
        todo1.setCompleted(false);
        todo1.setCreatedAt(LocalDateTime.now());
        todoRepository.save(todo1);

        Todo todo2 = new Todo();
        todo2.setTitle("Build Todo App Frontend");
        todo2.setDescription("Create a modern React/Next.js frontend for the todo application");
        todo2.setCompleted(false);
        todo2.setCreatedAt(LocalDateTime.now());
        todoRepository.save(todo2);

        Todo todo3 = new Todo();
        todo3.setTitle("Implement Authentication");
        todo3.setDescription("Add user authentication and authorization to the application");
        todo3.setCompleted(false);
        todo3.setCreatedAt(LocalDateTime.now());
        todoRepository.save(todo3);

        Todo todo4 = new Todo();
        todo4.setTitle("Write Unit Tests");
        todo4.setDescription("Create comprehensive unit tests for both backend and frontend");
        todo4.setCompleted(false);
        todo4.setCreatedAt(LocalDateTime.now());
        todoRepository.save(todo4);

        Todo todo5 = new Todo();
        todo5.setTitle("Deploy to Production");
        todo5.setDescription("Deploy the application to a cloud platform like AWS or Heroku");
        todo5.setCompleted(false);
        todo5.setCreatedAt(LocalDateTime.now());
        todoRepository.save(todo5);

        Todo todo6 = new Todo();
        todo6.setTitle("Buy groceries");
        todo6.setDescription("Milk, bread, eggs, and vegetables");
        todo6.setCompleted(true);
        todo6.setCreatedAt(LocalDateTime.now());
        todoRepository.save(todo6);

        Todo todo7 = new Todo();
        todo7.setTitle("Call mom");
        todo7.setDescription("Check in and see how she is doing");
        todo7.setCompleted(true);
        todo7.setCreatedAt(LocalDateTime.now());
        todoRepository.save(todo7);

        System.out.println("✅ Sample data loaded successfully!");
    }
} 