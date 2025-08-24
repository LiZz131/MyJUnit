package com.example.myjunit.core;

public class MyJUnit {
    public static void main(String[] args) {
        MyTestRunner runner = new MyTestRunner(TestClass.class);
        runner.runOnce();
    }
}
