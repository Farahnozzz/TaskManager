package com.example.taskmanager.service;

import org.springframework.stereotype.Service;

@Service
public class StringService {

    public String reverse(String input) {
        return new StringBuilder(input).reverse().toString();
    }

    public int countVowels(String input) {
        String vowels = "aeiouAEIOU";
        int count = 0;

        for (char c : input.toCharArray()) {
            if (vowels.indexOf(c) != -1) {
                count++;
            }
        }

        return count;
    }

    public String toUpper(String input) {
        return input.toUpperCase();
    }
}
