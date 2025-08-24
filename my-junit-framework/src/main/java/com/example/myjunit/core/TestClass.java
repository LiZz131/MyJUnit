package com.example.myjunit.core;

import com.example.myjunit.annotations.MyTest;
import com.example.myjunit.assertions.MyAssert;

public class TestClass {
    @MyTest
    public void testAddRight() {
        MyAssert.assertEquals(4, 2 + 2);
    } 

    @MyTest
    public void testAddWrong() {
        MyAssert.assertEquals(5, 2 + 2);
    }
}
