package testng;

import java.io.IOException;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import utilities.TestUtils;

public class Lisners extends TestUtils implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("Test case started");
        Reporter.log("Method name is : " + result.getName(), true);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("Test case passed");
        Reporter.log("Test Passed : " + result.getName(), true);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("Test case failed, screenshot captured");
        Reporter.log("Test Failed : " + result.getName(), true);

        try {
            getScreenshot();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

