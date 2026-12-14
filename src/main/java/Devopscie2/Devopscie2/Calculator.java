package Devopscie2.Devopscie2;

public class Calculator {

    public int add(int a, int b) {
        int unusedVariable = 10; // Simple code smell: unused local variable (java:S1481)
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division by zero is not allowed");
        }
        return a / b;
    }

    public boolean isPositive(int number) {
        return number > 0;
    }
}