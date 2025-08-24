package com.example.myjunit.assertions;

public class MyAssert {
    public static void assertEquals(Object expected, Object actual) {
        if (expected == null && actual == null) {
            return; // Both are null, considered equal
        }
        if (expected != null && expected.equals(actual)) {
            return; // Both are equal
        }
        throw new AssertionError("Assertion failed: expected [" + expected + "] but found [" + actual + "]");
    }

    public static void assertEquals(int expected, int actual) {
        if (expected == actual) {
            return; // Both are equal
        } else {
            throw new AssertionError("Assertion failed: expected [" + expected + "] but found [" + actual + "]");
        }
    }
}
