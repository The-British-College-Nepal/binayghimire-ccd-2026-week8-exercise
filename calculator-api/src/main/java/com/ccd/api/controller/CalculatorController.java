package com.ccd.api.controller;

import com.ccd.api.model.CalculationRequest;
import com.ccd.api.model.CalculationResponse;
import com.ccd.api.service.CalculatorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class CalculatorController {

    private final CalculatorService service;

    public CalculatorController(CalculatorService service) {
        this.service = service;
    }

    @GetMapping("/")
    public Map<String, String> health() {
        return Map.of("status", "ok", "service", "ccd-week8-calculator-api");
    }

    @GetMapping("/api/{operation}")
    public ResponseEntity<?> calculateGet(
            @PathVariable String operation,
            @RequestParam double a,
            @RequestParam double b) {
        try {
            double result = service.compute(operation, a, b);
            return ResponseEntity.ok(new CalculationResponse(operation, a, b, result));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
        }
    }

    @PostMapping("/api/calculate")
    public ResponseEntity<?> calculatePost(@RequestBody CalculationRequest request) {
        try {
            CalculationResponse resp = service.computeAndRecord(
                    request.getOperation(), request.getA(), request.getB());
            return ResponseEntity.status(HttpStatus.CREATED).body(resp);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
        }
    }

    @GetMapping("/api/history")
    public List<CalculationResponse> history() {
        return service.getHistory();
    }

    @DeleteMapping("/api/history")
    public Map<String, Object> clearHistory() {
        service.clearHistory();
        return Map.of("cleared", true);
    }
}
