package com.framespace.utils;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    private int passedCount = 0;
    private int failedCount = 0;
    private int skippedCount = 0;

    @Override
    public void onTestSuccess(ITestResult result) {
        passedCount++;

        System.out.println("\n=================================");
        System.out.println("✅ TEST PASSED");
        System.out.println("Test Name : " + result.getName());
        System.out.println("=================================\n");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        failedCount++;

        System.out.println("\n=================================");
        System.out.println("❌ TEST FAILED");
        System.out.println("Test Name : " + result.getName());

        Throwable throwable = result.getThrowable();

        if (throwable != null) {

            // Error Message
            System.out.println("\nReason:");
            System.out.println(throwable.getMessage());

            // Failed Function and Line Number
            System.out.println("\nFailure Location:");

            for (StackTraceElement element : throwable.getStackTrace()) {

                // Only show your project's classes
                if (element.getClassName().startsWith("com.framespace")) {

                    System.out.println(
                        "Class    : " + element.getClassName()
                    );

                    System.out.println(
                        "Method   : " + element.getMethodName()
                    );

                    System.out.println(
                        "Line No. : " + element.getLineNumber()
                    );

                    break; // Show only the first relevant failure
                }
            }
        }

        System.out.println("=================================\n");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        skippedCount++;

        System.out.println("\n=================================");
        System.out.println("⚠️ TEST SKIPPED");
        System.out.println("Test Name : " + result.getName());
        System.out.println("=================================\n");
    }

    @Override
    public void onFinish(ITestContext context) {

        System.out.println("\n========== TEST SUMMARY ==========");
        System.out.println("Total Tests : " + context.getAllTestMethods().length);
        System.out.println("Passed      : " + passedCount);
        System.out.println("Failed      : " + failedCount);
        System.out.println("Skipped     : " + skippedCount);
        System.out.println("==================================");
    }
}