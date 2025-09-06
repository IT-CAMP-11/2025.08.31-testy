package com.comarch.szkolenia.testy;

import org.junit.jupiter.api.*;

public class CalculatorTest {

    public CalculatorTest() {
        System.out.println("CalculatorTest created");
    }

    final static Calculator calculator = new Calculator();

    @BeforeAll
    public static void prepareOnce() {
        System.out.println("Preparing before all tests");
    }

    @BeforeEach
    public void prepare() {
        System.out.println("Preparing test data");
    }

    @AfterEach
    public void clean() {
        System.out.println("Cleaning test data");
    }

    @AfterAll
    public static void cleanOnce() {
        System.out.println("Cleaning after all tests");
    }

    @Test
    //@Disabled
    public void addTest() {
        int a = 7;
        int b = 5;
        int expected = 12;

        int actual = calculator.add(a, b);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void twoPositivesDivisionTest() {
        int a = 8;
        int b = 4;
        double expected = 2.0;

        double actual = calculator.divide(a, b);

        Assertions.assertEquals(expected, actual, 0.001);
    }

    @Test
    public void twoPositivesDivisionWithDecimalResultTest() {
        int a = 5;
        int b = 2;
        double expected = 2.5;

        double actual = calculator.divide(a, b);

        Assertions.assertEquals(expected, actual, 0.001);
    }

    @Test
    public void divideZeroTest() {
        int a = 0;
        int b = 5;
        double expected = 0.0;

        double actual = calculator.divide(a, b);

        Assertions.assertEquals(expected, actual, 0.001);
    }

    @Test
    public void divideByZeroTest() {
        int a = 5;
        int b = 0;

        Assertions.assertThrows(IllegalArgumentException.class, () -> calculator.divide(a, b));
    }
}
