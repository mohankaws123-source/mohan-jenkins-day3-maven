
package com.devops;

public class App {

    // Addition method
    public int add(int a, int b) {
        return a + b;
    }

    // Subtraction method
    public int subtract(int a, int b) {
        return a - b;
    }

    // Multiplication method
    public int multiply(int a, int b) {
        return a * b;
    }

    // Main method
    public static void main(String[] args) {

        App app = new App();

        System.out.println("================================");
        System.out.println(" Mohan - Jenkins Day 3 Maven Project ");
        System.out.println("================================");

        System.out.println("Addition: " + app.add(10, 20));
        System.out.println("Subtraction: " + app.subtract(20, 10));
        System.out.println("Multiplication: " + app.multiply(10, 10));
    }
}
