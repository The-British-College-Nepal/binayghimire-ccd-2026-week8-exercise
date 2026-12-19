package com.ccd.api.model;

import java.time.Instant;

public class CalculationResponse {
    private String operation;
    private double a;
    private double b;
    private double result;
    private Instant timestamp;

    public CalculationResponse() {}

    public CalculationResponse(String operation, double a, double b, double result) {
        this.operation = operation;
        this.a = a;
        this.b = b;
        this.result = result;
        this.timestamp = Instant.now();
    }

    public String getOperation() { return operation; }
    public double getA() { return a; }
    public double getB() { return b; }
    public double getResult() { return result; }
    public Instant getTimestamp() { return timestamp; }
}
