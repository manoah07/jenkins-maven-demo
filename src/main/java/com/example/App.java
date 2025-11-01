package com.example;

public class App {
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  Jenkins Maven Demo Application");
        System.out.println("========================================");
        
        App app = new App();
        
        System.out.println("\nTesting Calculator Methods:");
        System.out.println("5 + 3 = " + app.add(5, 3));
        System.out.println("5 - 3 = " + app.subtract(5, 3));
        System.out.println("5 * 3 = " + app.multiply(5, 3));
        System.out.println("6 / 3 = " + app.divide(6, 3));
        
        System.out.println("\n✅ Application executed successfully!");
        System.out.println("========================================");
    }
    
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
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return (double) a / b;
    }
    
    public boolean isEven(int number) {
        return number % 2 == 0;
    }
    
    public int factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Number must be non-negative");
        }
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }
}