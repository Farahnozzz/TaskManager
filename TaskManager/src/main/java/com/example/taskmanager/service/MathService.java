package com.example.taskmanager.service;

import com.example.taskmanager.exception.BadRequestException;
import org.springframework.stereotype.Service;

@Service
public class MathService {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new BadRequestException("Cannot divide by zero!");
        }
        return (double) a / b;
    }
}
