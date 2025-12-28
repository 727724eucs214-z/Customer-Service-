package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/")
    public Map<String, Object> home() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Customer Support Task Management System API");
        response.put("status", "Running");
        
        Map<String, String> endpoints = new HashMap<>();
        endpoints.put("Users", "/api/users");
        endpoints.put("Tasks", "/api/tasks");
        endpoints.put("Comments", "/api/comments");
        endpoints.put("Task Assignments", "/api/task-assignments");
        endpoints.put("Task Status Logs", "/api/task-status-logs");
        endpoints.put("H2 Console", "/h2-console");
        
        response.put("endpoints", endpoints);
        return response;
    }
}