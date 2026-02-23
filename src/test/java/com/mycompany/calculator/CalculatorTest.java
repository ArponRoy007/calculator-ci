package com.mycompany.calculator;

import junit.framework.TestCase;

public class CalculatorTest extends TestCase {
	
	public void testAdd() {
        Calculator calc = new Calculator();
        assertEquals(5, calc.add(2, 3));
    }

    public void testMul() {
        Calculator calc = new Calculator();
        assertEquals(6, calc.mul(2, 3));
    }

}
