package QKART_TESTNG;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenersTestNG implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
       QKART_Tests.takeScreenshot(QKART_Tests.driver, "onTestStart", "Test Case Started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        QKART_Tests.takeScreenshot(QKART_Tests.driver, "onTestSuccess", "Test Case Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        QKART_Tests.takeScreenshot(QKART_Tests.driver, "onTestFailure", "Test Case Failed");
    }

    
    
}
