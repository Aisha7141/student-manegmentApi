package com.data2410.studentmanegmentapi;

import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// Checks that the API is running and can reach the database
@RestController
public class HealthController {

    private final StudentRepository studentRepository;

    public HealthController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        try {
            studentRepository.count(); // simple query to test the database connection
            return ResponseEntity.ok(Map.of("status", "Healthy", "database", "Connected"));
        } catch (Exception e) {
            return ResponseEntity.status(503)
                    .body(Map.of("status", "Unhealthy", "database", "Disconnected"));
        }
    }
}