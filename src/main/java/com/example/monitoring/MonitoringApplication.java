package com.example.monitoring;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController // Added a simple controller for a quick test
public class MonitoringApplication {

    public static void main(String[] args) {
        SpringApplication.run(MonitoringApplication.class, args);
    }

    // A simple endpoint to test the application is running and generating HTTP metrics
    @GetMapping("/")
    public String welcome() {
        return "Application is running and Actuator endpoints are active at /actuator";
    }
}