package com.ccd.api.service;

import com.ccd.api.model.CalculationResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class CalculatorService {

    private final List<CalculationResponse> history = Collections.synchronizedList(new ArrayList<>());

    public double compute(String operation, double a, double b) {
        if (operation == null) {
            throw new IllegalArgumentException("Unknown operation: null");
        }
        return switch (operation) {
            case "add" -> a + b;
            case "subtract" -> a - b;
            case "multiply" -> a * b;
            case "divide" -> {
                if (b == 0) {
                    throw new IllegalArgumentException("Division by zero is not allowed");
                }
                yield a / b;
            }
            case "power" -> Math.pow(a, b);
            default -> throw new IllegalArgumentException("Unknown operation: " + operation);
        };
    }

    public CalculationResponse computeAndRecord(String operation, double a, double b) {
        // TODO (Step 2): Compute result via compute(), create CalculationResponse, add to history, and return it.
        throw new UnsupportedOperationException("TODO: implement computeAndRecord()");
    }

    public List<CalculationResponse> getHistory() {
        return List.copyOf(history);
    }

    public void clearHistory() {
        history.clear();
    }
}
