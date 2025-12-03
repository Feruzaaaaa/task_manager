package com.example.taskmanager.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import java.util.HashMap;
import java.util.Map;


@RestController
@RequestMapping("/strings")
public class StringController {


    @GetMapping("/reverse")
    public ResponseEntity<Map<String, String>> reverse(@RequestParam String input) {
        String reversed = new StringBuilder(input).reverse().toString();
        return ResponseEntity.ok(Map.of("result", reversed));
    }


    @GetMapping("/count-vowels")
    public ResponseEntity<Map<String, Integer>> countVowels(@RequestParam String input) {
        int vowels = 0;
        int consonants = 0;
        for (char c : input.toCharArray()) {
            if (Character.isLetter(c)) {
                char lower = Character.toLowerCase(c);
                if ("aeiou".indexOf(lower) >= 0) vowels++;
                else consonants++;
            }
        }
        Map<String, Integer> result = new HashMap<>();
        result.put("vowels", vowels);
        result.put("consonants", consonants);
        return ResponseEntity.ok(result);
    }


    @GetMapping("/to-upper")
    public ResponseEntity<Map<String, String>> toUpper(@RequestParam String input) {
        return ResponseEntity.ok(Map.of("result", input.toUpperCase()));
    }
}