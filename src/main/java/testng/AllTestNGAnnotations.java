package testng;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AllTestNGAnnotations extends commondatasetup{
	//Runs once before entire suite
	@BeforeSuite
    public void beforeSuite() {
        System.out.println("BeforeSuite - Setup environment (DB, Report)");
    }

    //  Runs before <test> tag in testng.xml
    @BeforeTest
    public void beforeTest() {
        System.out.println("BeforeTest - Launch browser / Test level setup");
    }

    //  Runs once before first test method in class
    @BeforeClass
    public void beforeClass() {
        System.out.println("BeforeClass - Initialize page objects");
    }

    //  Runs before each @Test method
    @BeforeMethod
    public void beforeMethod() {
        System.out.println("BeforeMethod - Login / Pre-condition");
    }

    //  Actual test case 1
    @Test
    public void testCase1() {
        System.out.println("Test Case 1 - Validate Login");
    }

    //  Actual test case 2
    @Test
    public void testCase2() {
        System.out.println("Test Case 2 - Validate Dashboard");
    }

    //  Runs after each @Test method
    @AfterMethod
    public void afterMethod() {
        System.out.println("AfterMethod - Logout / Cleanup");
    }

    // Runs once after all test methods in class
    @AfterClass
    public void afterClass() {
        System.out.println("AfterClass - Close browser");
    }

    //  Runs after <test> tag in testng.xml
    @AfterTest
    public void afterTest() {
        System.out.println("AfterTest - Test level cleanup");
    }

    //  Runs once after entire suite
    @AfterSuite
    public void afterSuite() {
        System.out.println("AfterSuite - Close DB / Flush Report");
    }
}


