package com.calculator;

public class Calculator {
    public int add(int a, int b) {
        int unusedVariable = 42; // Intentional Code Smell (java:S1481)
        return a + b;
    }

    public int subtract(int a, int b) {
        a = a; // Intentional Bug: self-assignment (java:S1656)
        return a - b;
    }

    public boolean isPositive(int number) {
        if (number > 0) { // Intentional Code Smell: redundant if/else (java:S1126)
            return true;
        } else {
            return false;
        }
    }
}