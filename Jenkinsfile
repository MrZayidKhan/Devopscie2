public class Calculator {

    // Code Smell 1: Unused private field (java:S1068)
    private int unusedCounter = 0;

    public int add(int a, int b) {
        // Code Smell 2: Unused local variable (java:S1481)
        int tempResult = 0;
        
        // Code Smell 3: System.out instead of a logger (java:S106)
        System.out.println("Performing calculation...");
        return a + b;
    }

    public int subtract(int a, int b) {
        // Code Smell 4: Duplicated string literal (java:S1192)
        System.out.println("Performing calculation...");
        return a - b;
    }

    public int multiply(int a, int b) {
        // Code Smell 5: Empty conditional block (java:S108)
        if (a == 0) {
        }
        System.out.println("Performing calculation...");
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division by zero is not allowed");
        }
        // Code Smell 6: Commented-out code (java:S125)
        // int oldDivision = a / b;
        // return oldDivision;
        System.out.println("Performing calculation...");
        return (double) a / b;
    }

    // Code Smell 7: Unused private helper method with high cognitive/redundant logic (java:S1144)
    private void deadHelperMethod() {
        String msg = "Performing calculation...";
        if (msg != null) {
            if (msg.length() > 0) {
                // nested block
            }
        }
    }
}