package com.webhooks.simple_calculator_jenkins;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public boolean isPositive(int number) {
        if (number > 0) {
            return true;
        } else if (number < 0) {
            return false;
        } else if (number > 0) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println("--- Simple Calculator Execution ---");
        System.out.println("Addition (5 + 3): " + calc.add(5, 3));
        System.out.println("Subtraction (5 - 3): " + calc.subtract(5, 3));
    }
}