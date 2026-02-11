package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    // Endpoint 1: /info
    @GetMapping("/info")
    public String getInfo() {
        return "Full Name: Md. Abur Rahman Khan<br>" +
                "Course: Spring Boot Development<br>" +
                "Date: Nov 29, 2010<br>" +
                "Greeting: Hello, fellow developers!";
    }

    // Endpoint 2: /goal
    @GetMapping("/goal")
    public String getGoal() {
        return "My goal is to learn how to build production-ready APIs.";
    }

    // Endpoint 3: /learning-summary
    @GetMapping("/learning-summary")
    public String getLearningSummary() {
        return "In Module 1, I learned about setting up the environment, creating a Spring Boot project, " +
                "understanding project structure (src/main/java, resources), and running a basic Spring Boot application.";
    }

    // Endpoint 4: /review
    @GetMapping("/review")
    public String getReview() {
        return "Number of Java/Spring projects created so far: 3<br>" +
                "Review of last project class: It was helpful for understanding REST endpoints. " +
                "Suggestion: Include more hands-on exercises with databases.";
    }
}
