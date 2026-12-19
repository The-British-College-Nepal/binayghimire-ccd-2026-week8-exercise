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
        // TODO (Step 1): Support "add", "subtract", "multiply", "divide" (throw IllegalArgumentException if b == 0),
        // and "power" (Math.pow(a, b)). Throw IllegalArgumentException for unknown operations.
        throw new UnsupportedOperationException("TODO: implement compute()");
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
