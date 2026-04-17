package com.demo;

public class TaxCalculator {
    
    // Calculates progressive tax based on income brackets
    public double calculateTax(double income) {
        if (income < 0) {
            throw new IllegalArgumentException("Income cannot be negative");
        }
        
        double tax = 0.0;
        
        if (income <= 10000) {
            tax = 0; // 0% tax for income up to $10,000
        } else if (income <= 50000) {
            tax = (income - 10000) * 0.10; // 10% tax for $10,001 - $50,000
        } else if (income <= 100000) {
            tax = (40000 * 0.10) + ((income - 50000) * 0.20); // 20% tax for $50,001 - $100,000
        } else {
            tax = (40000 * 0.10) + (50000 * 0.20) + ((income - 100000) * 0.30); // 30% above $100,000
        }
        
        return tax;
    }

    public static void main(String[] args) {
        System.out.println("=== Income Tax Calculator ===");
        TaxCalculator calculator = new TaxCalculator();
        
        double income1 = 8000;
        System.out.println("Tax for $" + income1 + " is: $" + calculator.calculateTax(income1));
        
        double income2 = 45000;
        System.out.println("Tax for $" + income2 + " is: $" + calculator.calculateTax(income2));
        
        double income3 = 120000;
        System.out.println("Tax for $" + income3 + " is: $" + calculator.calculateTax(income3));
    }
}
