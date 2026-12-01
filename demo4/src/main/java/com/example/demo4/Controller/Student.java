package com.example.demo4.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
public class Student {
    @GetMapping("/student/{id}")
    public String getStudent(@PathVariable int id) {
        return "Student ID: " + id;
    }
}