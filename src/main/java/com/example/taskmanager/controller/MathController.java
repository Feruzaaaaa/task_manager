package com.example.taskmanager.controller;


import com.example.taskmanager.exception.BadRequestException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import java.util.Map;


@RestController
@RequestMapping("/math")
public class MathController {


    @GetMapping("/add")
    public ResponseEntity<Map<String, Double>> add(@RequestParam double a, @RequestParam double b) {
        return ResponseEntity.ok(Map.of("result", a + b));
    }


    @GetMapping("/subtract")
    public ResponseEntity<Map<String, Double>> subtract(@RequestParam double a, @RequestParam double b) {
        return ResponseEntity.ok(Map.of("result", a - b));
    }


    @GetMapping("/multiply")
    public ResponseEntity<Map<String, Double>> multiply(@RequestParam double a, @RequestParam double b) {
        return ResponseEntity.ok(Map.of("result", a * b));
    }


    @GetMapping("/divide")
    public ResponseEntity<Map<String, Double>> divide(@RequestParam double a, @RequestParam double b) {
        if (b == 0.0) {
            throw new BadRequestException("Division by zero is not allowed.");
        }
        return ResponseEntity.ok(Map.of("result", a / b));
    }
}