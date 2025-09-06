package com.comarch.szkolenia.testy;

public class Calculator {

    public Calculator() {
        System.out.println("Calculator created");
    }

    public int add(int a, int b) {
        return a+b;
    }

    public double divide(int a, int b) {
        if(b == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return ((double) a) / ((double) b);
    }
}
