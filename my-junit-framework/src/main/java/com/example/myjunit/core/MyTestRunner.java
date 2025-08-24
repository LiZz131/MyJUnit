package com.example.myjunit.core;

import com.example.myjunit.annotations.*;
import com.example.myjunit.assertions.*;
import java.lang.reflect.*;
import java.util.*;
import java.util.concurrent.*;


public class MyTestRunner {
    private final Class<?> testClass;
    private final TestResult result = new TestResult();
    
    public MyTestRunner(Class<?> testClass) {
        this.testClass = testClass;
    }

    public void runOnce() {
        Method[] methods = testClass.getDeclaredMethods();
        List<Method> testMethods = new ArrayList<>();
        for (Method method : methods) {
            if (method.isAnnotationPresent(MyTest.class)) {
                testMethods.add(method);
            }
        }

        for (Method testMethod : testMethods) {
            try {
                Object testInstance = testClass.getDeclaredConstructor().newInstance();
                testMethod.setAccessible(true);
                testMethod.invoke(testInstance);
                System.out.println("Test " + testMethod.getName() + " passed.");
            } catch (Exception e) {
                System.out.println("Test " + testMethod.getName() + " failed: " + e.getCause());
            } catch (AssertionError e) {
                System.out.println("Test " + testMethod.getName() + " failed: " + e.getMessage());
            }
        }
        return;
    }
}
