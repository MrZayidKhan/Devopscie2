package Devopscie2.Devopscie2;

public class Calculator {

    public int add(int a, int b) {
        int result = 0;      // Code smell (java:S1854): Dead store - value is immediately overwritten
        result = a + b;
        return result;
    }

    public int subtract(int a, int b) {
        if (a == 0) {        // Code smell (java:S108): Empty block of code
        }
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
        if (number > 0) {    // Code smell (java:S1126): Return of boolean literal can be simplified
            return true;
        } else {
            return false;
        }
    }

    private void unusedHelper() { // Code smell (java:S1144): Unused private method
        int x = 1;
        x = 2;
    }
}