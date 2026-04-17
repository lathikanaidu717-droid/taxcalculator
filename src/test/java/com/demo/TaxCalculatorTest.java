package com.demo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TaxCalculatorTest {

    private TaxCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new TaxCalculator();
    }

    @Test
    void testNoTaxForLowIncome() {
        assertEquals(0.0, calculator.calculateTax(5000), 0.001);
        assertEquals(0.0, calculator.calculateTax(10000), 0.001);
    }

    @Test
    void testTenPercentTaxBracket() {
        // ($20000 - $10000) * 10% = $1000
        assertEquals(1000.0, calculator.calculateTax(20000), 0.001);
        // ($50000 - $10000) * 10% = $4000
        assertEquals(4000.0, calculator.calculateTax(50000), 0.001);
    }

    @Test
    void testTwentyPercentTaxBracket() {
        // $4000 + (($60000 - $50000) * 20%) = $6000
        assertEquals(6000.0, calculator.calculateTax(60000), 0.001); 
        // $4000 + (($100000 - $50000) * 20%) = $14000
        assertEquals(14000.0, calculator.calculateTax(100000), 0.001); 
    }

    @Test
    void testThirtyPercentTaxBracket() {
        // $14000 + (($120000 - $100000) * 30%) = $20000
        assertEquals(20000.0, calculator.calculateTax(120000), 0.001); 
    }

    @Test
    void testNegativeIncomeThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateTax(-5000);
        });
    }
}
